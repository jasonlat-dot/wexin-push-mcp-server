package com.jasonlat.infrastructure.adapter;

import com.google.common.cache.Cache;
import com.jasonlat.config.WeiXinApiProperties;
import com.jasonlat.domain.adapter.IWechatPort;
import com.jasonlat.domain.model.WeChatTemplateMessageResponse;
import com.jasonlat.domain.model.WeiXinNoticeFunctionRequest;
import com.jasonlat.domain.model.WeiXinNoticeFunctionResponse;
import com.jasonlat.infrastructure.gateway.IWechatApiService;
import com.jasonlat.infrastructure.gateway.dto.WechatTemplateMessageDTO;
import com.jasonlat.infrastructure.gateway.dto.WechatTokenResponseDTO;
import com.jasonlat.type.utils.WeChatResponseUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import retrofit2.Call;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class WechatPort implements IWechatPort {

    @Resource
    private WeiXinApiProperties properties;

    @Resource
    private IWechatApiService wechatApiService;

    @Resource
    private Cache<String, String> wechatAccessTokenCache;

    @Override
    public WeiXinNoticeFunctionResponse wechatNotice(WeiXinNoticeFunctionRequest request) throws IOException {
        // 1. 获取 accessToken
        String accessToken = wechatAccessTokenCache.getIfPresent(properties.getAppid());
        if (null == accessToken) {
            Call<WechatTokenResponseDTO> call = wechatApiService.getToken("client_credential", properties.getAppid(), properties.getAppsecret());
            WechatTokenResponseDTO wechatTokenResponseDTO = call.execute().body();
            assert wechatTokenResponseDTO != null;
            accessToken = wechatTokenResponseDTO.getAccess_token();
            wechatAccessTokenCache.put(properties.getAppid(), accessToken);
        }

        // 2. 发送模板消息
        Map<String, Map<String, String>> data = new HashMap<>();
        WechatTemplateMessageDTO.put(data, WechatTemplateMessageDTO.TemplateKey.platform, request.getPlatform());
        WechatTemplateMessageDTO.put(data, WechatTemplateMessageDTO.TemplateKey.subject, request.getSubject());
        WechatTemplateMessageDTO.put(data, WechatTemplateMessageDTO.TemplateKey.description, request.getDescription());

        WechatTemplateMessageDTO templateMessageDTO = new WechatTemplateMessageDTO(properties.getTouser(), properties.getTemplate_id());
        templateMessageDTO.setUrl(request.getJumpUrl());
        templateMessageDTO.setData(data);

        Call<WeChatTemplateMessageResponse> call = wechatApiService.sendMessage(accessToken, templateMessageDTO);
        WeChatTemplateMessageResponse weChatTemplateMessageResponse = call.execute().body();

        // 3. 使用枚举类处理模板消息响应结果
        WeiXinNoticeFunctionResponse weiXinNoticeFunctionResponse = new WeiXinNoticeFunctionResponse();
        
        if (weChatTemplateMessageResponse != null) {
            // 使用WeChatResponseUtil验证响应是否成功
            boolean isSuccess = WeChatResponseUtil.isSuccess(weChatTemplateMessageResponse);
            weiXinNoticeFunctionResponse.setSuccess(isSuccess);
            
            if (isSuccess) {
                // 成功时设置消息ID和成功信息
                weiXinNoticeFunctionResponse.setMessageId(weChatTemplateMessageResponse.getMessageId());
                weiXinNoticeFunctionResponse.setMessage("模板消息发送成功");
                log.info("✅ 微信模板消息发送成功，消息ID: {}", weChatTemplateMessageResponse.getMessageId());
            } else {
                // 失败时获取错误信息
                String errorDescription = WeChatResponseUtil.getErrorDescription(weChatTemplateMessageResponse);
                
                weiXinNoticeFunctionResponse.setErrorCode(weChatTemplateMessageResponse.getErrorCode());
                weiXinNoticeFunctionResponse.setMessage(errorDescription);
                
                // 直接打印错误信息
                log.error("❌ 微信模板消息发送失败: 错误码={}, 错误信息={}", 
                        weChatTemplateMessageResponse.getErrorCode(), errorDescription);
            }
        } else {
            // 响应为空的情况
            weiXinNoticeFunctionResponse.setSuccess(false);
            weiXinNoticeFunctionResponse.setMessage("微信接口响应为空");
            log.error("❌ 微信模板消息发送失败: 接口响应为空");
        }

        return weiXinNoticeFunctionResponse;
    }
}
