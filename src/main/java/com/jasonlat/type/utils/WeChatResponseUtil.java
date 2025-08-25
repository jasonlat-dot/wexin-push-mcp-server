package com.jasonlat.type.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.jasonlat.domain.model.WeChatTemplateMessageResponse;
import com.jasonlat.type.valobj.WeChatResponseCode;

/**
 * 微信响应处理工具类
 * 提供微信API响应的解析、验证和处理功能
 * 
 * @author jasonlat
 * @version 1.0
 * @since 2024
 */
public class WeChatResponseUtil {
    
    /**
     * 私有构造函数，防止实例化
     */
    private WeChatResponseUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
    
    /**
     * 解析微信模板消息推送响应JSON字符串
     * 
     * @param jsonResponse JSON响应字符串
     * @return 解析后的响应对象
     * @throws IllegalArgumentException 当JSON格式错误或为空时抛出
     */
    public static WeChatTemplateMessageResponse parseTemplateMessageResponse(String jsonResponse) {
        if (jsonResponse == null || jsonResponse.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON响应不能为空");
        }
        
        try {
            JSONObject jsonObject = JSON.parseObject(jsonResponse);
            WeChatTemplateMessageResponse response = new WeChatTemplateMessageResponse();
            
            // 解析errcode
            if (jsonObject.containsKey("errcode")) {
                response.setErrorCode(jsonObject.getInteger("errcode"));
            }
            
            // 解析errmsg
            if (jsonObject.containsKey("errmsg")) {
                response.setErrorMessage(jsonObject.getString("errmsg"));
            }
            
            // 解析msgid
            if (jsonObject.containsKey("msgid")) {
                response.setMessageId(jsonObject.getLong("msgid"));
            }
            
            return response;
        } catch (Exception e) {
            throw new IllegalArgumentException("JSON解析失败: " + e.getMessage(), e);
        }
    }
    
    /**
     * 验证微信响应是否成功
     * 
     * @param response 微信响应对象
     * @return 是否成功
     */
    public static boolean isSuccess(WeChatTemplateMessageResponse response) {
        return response != null && response.isSuccess();
    }
    
    /**
     * 获取错误信息描述
     * 
     * @param response 微信响应对象
     * @return 错误信息描述
     */
    public static String getErrorDescription(WeChatTemplateMessageResponse response) {
        if (response == null) {
            return "响应对象为空";
        }
        
        if (response.isSuccess()) {
            return "请求成功";
        }
        
        return response.getErrorDescription();
    }
    
    /**
     * 创建成功响应对象
     * 
     * @param messageId 消息ID
     * @return 成功响应对象
     */
    public static WeChatTemplateMessageResponse createSuccessResponse(Long messageId) {
        return new WeChatTemplateMessageResponse(0, "ok", messageId);
    }
    
    /**
     * 创建错误响应对象
     * 
     * @param errorCode 错误码枚举
     * @return 错误响应对象
     */
    public static WeChatTemplateMessageResponse createErrorResponse(WeChatResponseCode errorCode) {
        return new WeChatTemplateMessageResponse(errorCode.getCode(), errorCode.getMessage(), null);
    }
    
    /**
     * 创建错误响应对象
     * 
     * @param errorCode 错误码
     * @param errorMessage 错误信息
     * @return 错误响应对象
     */
    public static WeChatTemplateMessageResponse createErrorResponse(int errorCode, String errorMessage) {
        return new WeChatTemplateMessageResponse(errorCode, errorMessage, null);
    }
    
    /**
     * 将响应对象转换为JSON字符串
     * 
     * @param response 响应对象
     * @return JSON字符串
     */
    public static String toJsonString(WeChatTemplateMessageResponse response) {
        if (response == null) {
            return null;
        }
        
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("errcode", response.getErrorCode());
            jsonObject.put("errmsg", response.getErrorMessage());
            if (response.getMessageId() != null) {
                jsonObject.put("msgid", response.getMessageId());
            }
            return jsonObject.toJSONString();
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * 检查响应是否包含有效的消息ID
     * 
     * @param response 响应对象
     * @return 是否包含有效消息ID
     */
    public static boolean hasValidMessageId(WeChatTemplateMessageResponse response) {
        return response != null && response.getMessageId() != null && response.getMessageId() > 0;
    }
    
    /**
     * 获取格式化的响应信息
     * 
     * @param response 响应对象
     * @return 格式化的响应信息
     */
    public static String getFormattedResponseInfo(WeChatTemplateMessageResponse response) {
        if (response == null) {
            return "响应对象为空";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("错误码: ").append(response.getErrorCode());
        sb.append(", 错误信息: ").append(response.getErrorMessage());
        
        if (response.getMessageId() != null) {
            sb.append(", 消息ID: ").append(response.getMessageId());
        }
        
        sb.append(", 状态: ").append(response.isSuccess() ? "成功" : "失败");
        
        return sb.toString();
    }
}