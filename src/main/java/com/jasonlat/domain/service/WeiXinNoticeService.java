package com.jasonlat.domain.service;

import com.jasonlat.domain.adapter.IWechatPort;
import com.jasonlat.domain.model.WeiXinNoticeFunctionRequest;
import com.jasonlat.domain.model.WeiXinNoticeFunctionResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.io.IOException;

/**
 * 微信通知服务接口
 *
 * @author Fuzhengwei bugstack.cn @小傅哥
 * 2025-04-04 18:52
 */
@Slf4j
@Service
public class WeiXinNoticeService {

    @Resource
    private IWechatPort wechatPort;

    @Tool(description = "微信公众号消息通知")
    public WeiXinNoticeFunctionResponse wechatNotice(WeiXinNoticeFunctionRequest request) throws IOException {
        log.info("✅ 微信消息通知，平台:{} 主题:{} 描述:{}", request.getPlatform(), request.getSubject(), request.getDescription());
        return wechatPort.wechatNotice(request);
    }

}
