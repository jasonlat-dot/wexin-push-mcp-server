package com.jasonlat.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jasonlat.type.valobj.WeChatResponseCode;

/**
 * 微信模板消息推送响应实体类
 * 封装微信模板消息推送API的返回结果
 * 
 * @author jasonlat
 * @version 1.0
 * @since 2024
 */
public class WeChatTemplateMessageResponse {
    
    /** 错误码 */
    @JsonProperty("errcode")
    private Integer errorCode;
    
    /** 错误信息 */
    @JsonProperty("errmsg")
    private String errorMessage;
    
    /** 消息ID */
    @JsonProperty("msgid")
    private Long messageId;
    
    /**
     * 默认构造函数
     */
    public WeChatTemplateMessageResponse() {
    }
    
    /**
     * 构造函数
     * 
     * @param errorCode 错误码
     * @param errorMessage 错误信息
     * @param messageId 消息ID
     */
    public WeChatTemplateMessageResponse(Integer errorCode, String errorMessage, Long messageId) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.messageId = messageId;
    }
    
    /**
     * 获取错误码
     * 
     * @return 错误码
     */
    public Integer getErrorCode() {
        return errorCode;
    }
    
    /**
     * 设置错误码
     * 
     * @param errorCode 错误码
     */
    public void setErrorCode(Integer errorCode) {
        this.errorCode = errorCode;
    }
    
    /**
     * 获取错误信息
     * 
     * @return 错误信息
     */
    public String getErrorMessage() {
        return errorMessage;
    }
    
    /**
     * 设置错误信息
     * 
     * @param errorMessage 错误信息
     */
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
    
    /**
     * 获取消息ID
     * 
     * @return 消息ID
     */
    public Long getMessageId() {
        return messageId;
    }
    
    /**
     * 设置消息ID
     * 
     * @param messageId 消息ID
     */
    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }
    
    /**
     * 判断请求是否成功
     * 
     * @return 是否成功
     */
    public boolean isSuccess() {
        return errorCode != null && errorCode == 0;
    }
    
    /**
     * 获取对应的错误码枚举
     * 
     * @return 错误码枚举
     */
    public WeChatResponseCode getWeChatErrorCode() {
        if (errorCode == null) {
            return null;
        }
        return WeChatResponseCode.getByCode(errorCode);
    }
    
    /**
     * 获取错误描述（优先使用枚举中的描述）
     * 
     * @return 错误描述
     */
    public String getErrorDescription() {
        WeChatResponseCode weChatResponseCode = getWeChatErrorCode();
        if (weChatResponseCode != null) {
            return weChatResponseCode.getMessage();
        }
        return errorMessage;
    }
    
    @Override
    public String toString() {
        return String.format(
            "WeChatTemplateMessageResponse{errorCode=%d, errorMessage='%s', messageId=%d}",
            errorCode, errorMessage, messageId
        );
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        WeChatTemplateMessageResponse that = (WeChatTemplateMessageResponse) obj;
        
        if (errorCode != null ? !errorCode.equals(that.errorCode) : that.errorCode != null) {
            return false;
        }
        if (errorMessage != null ? !errorMessage.equals(that.errorMessage) : that.errorMessage != null) {
            return false;
        }
        return messageId != null ? messageId.equals(that.messageId) : that.messageId == null;
    }
    
    @Override
    public int hashCode() {
        int result = errorCode != null ? errorCode.hashCode() : 0;
        result = 31 * result + (errorMessage != null ? errorMessage.hashCode() : 0);
        result = 31 * result + (messageId != null ? messageId.hashCode() : 0);
        return result;
    }
}