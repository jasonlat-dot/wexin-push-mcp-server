package com.jasonlat.domain.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

/**
 * 微信通知功能响应实体类
 * 用于封装微信模板消息推送的响应结果
 *
 * @author jasonlat
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WeiXinNoticeFunctionResponse {

    /**
     * 操作是否成功
     */
    @JsonProperty(required = true, value = "success")
    @JsonPropertyDescription("操作是否成功")
    private boolean success;

    /**
     * 微信消息ID（成功时返回）
     */
    @JsonProperty(value = "messageId")
    @JsonPropertyDescription("微信消息ID")
    private Long messageId;

    /**
     * 响应消息（成功或失败的描述信息）
     */
    @JsonProperty(value = "message")
    @JsonPropertyDescription("响应消息")
    private String message;

    /**
     * 错误码（失败时返回）
     */
    @JsonProperty(value = "errorCode")
    @JsonPropertyDescription("错误码")
    private Integer errorCode;

}
