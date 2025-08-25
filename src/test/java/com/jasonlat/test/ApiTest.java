package com.jasonlat.test;

import com.alibaba.fastjson2.JSON;
import com.jasonlat.config.WeiXinApiProperties;
import com.jasonlat.domain.model.WeChatTemplateMessageResponse;
import com.jasonlat.infrastructure.gateway.IWechatApiService;
import com.jasonlat.infrastructure.gateway.dto.WechatTemplateMessageDTO;
import com.jasonlat.infrastructure.gateway.dto.WechatTokenResponseDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import retrofit2.Call;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class ApiTest {

    @Resource
    private WeiXinApiProperties wechatApiProperties;
    @Resource
    private IWechatApiService WechatApiService;

    private String accessToken = "95_9hzUyrknsgjT0I6bGbgseDX_6NNd2UR0kfn_b6ggE1YxaMmuntxm4Qie5hJoUvvZhigJvszUpGnwPWqk8lZNeb_A7q2gLiSL12exnrnDnmZlLGZZvX-KBikQZyQZWWgAFAJGG";

    @Before
    public void before() throws IOException {
        Call<WechatTokenResponseDTO> call = WechatApiService.getToken("client_credential", wechatApiProperties.getAppid(), wechatApiProperties.getAppsecret());
        WechatTokenResponseDTO WechatTokenResponseDTO = call.execute().body();
        assert WechatTokenResponseDTO != null;
//        accessToken = WechatTokenResponseDTO.getAccess_token();
        log.info("Wechat accessToken:{}", accessToken);
        System.out.println("Wechat accessToken: " + accessToken);
    }

    @Test
    public void test_template_message() throws IOException {
        Map<String, Map<String, String>> data = new HashMap<>();
        WechatTemplateMessageDTO.put(data, WechatTemplateMessageDTO.TemplateKey.platform, "CSDN");
        WechatTemplateMessageDTO.put(data, WechatTemplateMessageDTO.TemplateKey.subject, "Java求职面试：从Spring Boot到微服务的技术探索");
        WechatTemplateMessageDTO.put(data, WechatTemplateMessageDTO.TemplateKey.description, "面试官是一位经验丰富且严肃的技术大牛，而谢飞机则是以幽默著称的“水货”程序员。：Elasticsearch用于存储，Logstash用于日志收集和传输。");

        WechatTemplateMessageDTO templateMessageDTO = new WechatTemplateMessageDTO(wechatApiProperties.getTouser(), wechatApiProperties.getTemplate_id());
        log.info("请求参数:{}", JSON.toJSONString(templateMessageDTO));
        System.out.println("请求参数:" + JSON.toJSONString(templateMessageDTO));

        templateMessageDTO.setUrl("https://blog.csdn.net/m0_62310006/article/details/150719566?spm=1001.2014.3001.5501");
        templateMessageDTO.setData(data);

        Call<WeChatTemplateMessageResponse> weChatTemplateMessageResponseCall = WechatApiService.sendMessage(accessToken, templateMessageDTO);
        WeChatTemplateMessageResponse body = weChatTemplateMessageResponseCall.execute().body();

        log.info("响应结果:{}", JSON.toJSONString(body));
        System.out.println("响应结果:" + JSON.toJSONString(body));
    }

}
