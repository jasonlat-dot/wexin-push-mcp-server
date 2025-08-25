package com.jasonlat;

import com.jasonlat.domain.model.WeChatTemplateMessageResponse;
import com.jasonlat.type.utils.WeChatResponseUtil;
import com.jasonlat.type.valobj.WeChatResponseCode;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 微信响应处理测试类
 * 测试微信模板消息推送响应的解析和处理功能
 * 
 * @author jasonlat
 * @version 1.0
 * @since 2025
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(classes = McpServerApplication.class)
class WeChatResponseTest {
    
    /**
     * 测试成功响应的解析
     */
    @Test
    void testParseSuccessResponse() {
        String jsonResponse = "{\"errcode\":0,\"errmsg\":\"ok\",\"msgid\":200228332}";
        
        WeChatTemplateMessageResponse response = WeChatResponseUtil.parseTemplateMessageResponse(jsonResponse);
        
        assertNotNull(response);
        assertEquals(0, response.getErrorCode());
        assertEquals("ok", response.getErrorMessage());
        assertEquals(200228332L, response.getMessageId());
        assertTrue(response.isSuccess());
        assertTrue(WeChatResponseUtil.isSuccess(response));
        assertTrue(WeChatResponseUtil.hasValidMessageId(response));

        System.out.println("✅ 解析结果: " + response);
    }
    
    /**
     * 测试错误响应的解析
     */
    @Test
    void testParseErrorResponse() {
        String jsonResponse = "{\"errcode\":40001,\"errmsg\":\"验证失败\"}";
        
        WeChatTemplateMessageResponse response = WeChatResponseUtil.parseTemplateMessageResponse(jsonResponse);
        
        assertNotNull(response);
        assertEquals(40001, response.getErrorCode());
        assertEquals("验证失败", response.getErrorMessage());
        assertNull(response.getMessageId());
        assertFalse(response.isSuccess());
        assertFalse(WeChatResponseUtil.isSuccess(response));
        assertFalse(WeChatResponseUtil.hasValidMessageId(response));
    }
    
    /**
     * 测试错误码枚举的获取
     */
    @Test
    void testGetWeChatErrorCode() {
        WeChatTemplateMessageResponse response = new WeChatTemplateMessageResponse(40001, "验证失败", null);
        
        WeChatResponseCode errorCode = response.getWeChatErrorCode();
        
        assertNotNull(errorCode);
        assertEquals(WeChatResponseCode.VERIFY_FAILED, errorCode);
        assertEquals(40001, errorCode.getCode());
        assertEquals("验证失败", errorCode.getMessage());
    }
    
    /**
     * 测试根据错误码获取枚举
     */
    @Test
    void testGetErrorCodeByCode() {
        WeChatResponseCode successCode = WeChatResponseCode.getByCode(0);
        WeChatResponseCode verifyFailedCode = WeChatResponseCode.getByCode(40001);
        WeChatResponseCode unknownCode = WeChatResponseCode.getByCode(99999);
        
        assertEquals(WeChatResponseCode.SUCCESS, successCode);
        assertEquals(WeChatResponseCode.VERIFY_FAILED, verifyFailedCode);
    }
    
    /**
     * 测试创建成功响应
     */
    @Test
    void testCreateSuccessResponse() {
        Long messageId = 123456789L;
        WeChatTemplateMessageResponse response = WeChatResponseUtil.createSuccessResponse(messageId);
        
        assertNotNull(response);
        assertEquals(0, response.getErrorCode());
        assertEquals("ok", response.getErrorMessage());
        assertEquals(messageId, response.getMessageId());
        assertTrue(response.isSuccess());
    }
    
    /**
     * 测试创建错误响应
     */
    @Test
    void testCreateErrorResponse() {
        WeChatTemplateMessageResponse response = WeChatResponseUtil.createErrorResponse(WeChatResponseCode.VERIFY_FAILED);
        
        assertNotNull(response);
        assertEquals(40001, response.getErrorCode());
        assertEquals("验证失败", response.getErrorMessage());
        assertNull(response.getMessageId());
        assertFalse(response.isSuccess());
    }
    
    /**
     * 测试JSON字符串转换
     */
    @Test
    void testToJsonString() {
        WeChatTemplateMessageResponse response = new WeChatTemplateMessageResponse(0, "ok", 200228332L);
        String jsonString = WeChatResponseUtil.toJsonString(response);
        System.out.println("✅ 转换结果: " + jsonString);
        assertNotNull(jsonString);
    }
    
    /**
     * 测试格式化响应信息
     */
    @Test
    void testGetFormattedResponseInfo() {
        WeChatTemplateMessageResponse successResponse = new WeChatTemplateMessageResponse(0, "ok", 200228332L);
        WeChatTemplateMessageResponse errorResponse = new WeChatTemplateMessageResponse(40001, "验证失败", null);
        
        String successInfo = WeChatResponseUtil.getFormattedResponseInfo(successResponse);
        String errorInfo = WeChatResponseUtil.getFormattedResponseInfo(errorResponse);
        
        assertTrue(successInfo.contains("错误码: 0"));
        assertTrue(successInfo.contains("状态: 成功"));
        assertTrue(successInfo.contains("消息ID: 200228332"));
        
        assertTrue(errorInfo.contains("错误码: 40001"));
        assertTrue(errorInfo.contains("状态: 失败"));
        assertTrue(errorInfo.contains("错误信息: 验证失败"));
    }
    
    /**
     * 测试无效JSON的处理
     */
    @Test
    void testParseInvalidJson() {
        String invalidJson = "{invalid json}";
        
        assertThrows(IllegalArgumentException.class, () -> {
            WeChatResponseUtil.parseTemplateMessageResponse(invalidJson);
        });
    }
    
    /**
     * 测试空JSON的处理
     */
    @Test
    void testParseEmptyJson() {
        assertThrows(IllegalArgumentException.class, () -> {
            WeChatResponseUtil.parseTemplateMessageResponse("");
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            WeChatResponseUtil.parseTemplateMessageResponse(null);
        });
    }
}