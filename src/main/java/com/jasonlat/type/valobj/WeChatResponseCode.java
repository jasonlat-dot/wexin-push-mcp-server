package com.jasonlat.type.valobj;

/**
 * 微信API错误码枚举
 * 定义了微信模板消息推送等API调用可能返回的错误码及其说明
 * 
 * @author jasonlat
 * @version 1.0
 * @since 2024
 */
public enum WeChatResponseCode {
    
    /** 请求成功 */
    SUCCESS(0, "请求成功"),
    
    /** 系统繁忙 */
    SYSTEM_BUSY(-1, "系统繁忙"),
    
    /** 验证失败 */
    VERIFY_FAILED(40001, "验证失败"),
    
    /** 不合法的凭证类型 */
    INVALID_CREDENTIAL_TYPE(40002, "不合法的凭证类型"),
    
    /** 不合法的OpenID */
    INVALID_OPENID(40003, "不合法的OpenID"),
    
    /** 不合法的媒体文件类型 */
    INVALID_MEDIA_TYPE(40004, "不合法的媒体文件类型"),
    
    /** 不合法的文件类型 */
    INVALID_FILE_TYPE(40005, "不合法的文件类型"),
    
    /** 不合法的文件大小 */
    INVALID_FILE_SIZE(40006, "不合法的文件大小"),
    
    /** 不合法的媒体文件id */
    INVALID_MEDIA_ID(40007, "不合法的媒体文件id"),
    
    /** 不合法的消息类型 */
    INVALID_MESSAGE_TYPE(40008, "不合法的消息类型"),
    
    /** 不合法的图片文件大小 */
    INVALID_IMAGE_SIZE(40009, "不合法的图片文件大小"),
    
    /** 不合法的语音文件大小 */
    INVALID_VOICE_SIZE(40010, "不合法的语音文件大小"),
    
    /** 不合法的视频文件大小 */
    INVALID_VIDEO_SIZE(40011, "不合法的视频文件大小"),
    
    /** 不合法的缩略图文件大小 */
    INVALID_THUMB_SIZE(40012, "不合法的缩略图文件大小"),
    
    /** 不合法的APPID */
    INVALID_APPID(40013, "不合法的APPID"),
    
    /** 缺少access_token参数 */
    MISSING_ACCESS_TOKEN(41001, "缺少access_token参数"),
    
    /** 缺少appid参数 */
    MISSING_APPID(41002, "缺少appid参数"),
    
    /** 缺少refresh_token参数 */
    MISSING_REFRESH_TOKEN(41003, "缺少refresh_token参数"),
    
    /** 缺少secret参数 */
    MISSING_SECRET(41004, "缺少secret参数"),
    
    /** 缺少多媒体文件数据 */
    MISSING_MEDIA_DATA(41005, "缺少多媒体文件数据"),
    
    /** access_token超时 */
    ACCESS_TOKEN_TIMEOUT(41006, "access_token超时"),
    
    /** 需要GET请求 */
    NEED_GET_REQUEST(42001, "需要GET请求"),
    
    /** 需要POST请求 */
    NEED_POST_REQUEST(43002, "需要POST请求"),
    
    /** 需要HTTPS请求 */
    NEED_HTTPS_REQUEST(43003, "需要HTTPS请求"),
    
    /** 多媒体文件为空 */
    EMPTY_MEDIA_FILE(44001, "多媒体文件为空"),
    
    /** POST的数据包为空 */
    EMPTY_POST_DATA(44002, "POST的数据包为空"),
    
    /** 图文消息内容为空 */
    EMPTY_NEWS_CONTENT(44003, "图文消息内容为空"),
    
    /** 多媒体文件大小超过限制 */
    MEDIA_SIZE_EXCEED_LIMIT(45001, "多媒体文件大小超过限制"),
    
    /** 消息内容超过限制 */
    MESSAGE_CONTENT_EXCEED_LIMIT(45002, "消息内容超过限制"),
    
    /** 标题字段超过限制 */
    TITLE_EXCEED_LIMIT(45003, "标题字段超过限制"),
    
    /** 描述字段超过限制 */
    DESCRIPTION_EXCEED_LIMIT(45004, "描述字段超过限制"),
    
    /** 链接字段超过限制 */
    LINK_EXCEED_LIMIT(45005, "链接字段超过限制"),
    
    /** 图片链接字段超过限制 */
    IMAGE_LINK_EXCEED_LIMIT(45006, "图片链接字段超过限制"),
    
    /** 语音播放时间超过限制 */
    VOICE_TIME_EXCEED_LIMIT(45007, "语音播放时间超过限制"),
    
    /** 图文消息超过限制 */
    NEWS_EXCEED_LIMIT(45008, "图文消息超过限制"),
    
    /** 接口调用超过限制 */
    API_CALL_EXCEED_LIMIT(45009, "接口调用超过限制"),
    
    /** 不存在媒体数据 */
    MEDIA_DATA_NOT_EXIST(46001, "不存在媒体数据"),
    
    /** 解析JSON/XML内容错误 */
    PARSE_JSON_XML_ERROR(47001, "解析JSON/XML内容错误"),

    /** 创建错误响应 */
    SERVER_ERROR(500, "错误系统");
    
    /** 错误码 */
    private final int code;
    
    /** 错误描述 */
    private final String message;
    
    /**
     * 构造函数
     * 
     * @param code 错误码
     * @param message 错误描述
     */
    WeChatResponseCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 获取错误码
     * 
     * @return 错误码
     */
    public int getCode() {
        return code;
    }
    
    /**
     * 获取错误描述
     * 
     * @return 错误描述
     */
    public String getMessage() {
        return message;
    }

    /**
     * 根据错误码获取对应的枚举值
     * 
     * @param code 错误码
     * @return 对应的枚举值，如果未找到则返回null
     */
    public static WeChatResponseCode getByCode(int code) {
        for (WeChatResponseCode errorCode : values()) {
            if (errorCode.getCode() == code) {
                return errorCode;
            }
        }
        return SERVER_ERROR;
    }
    
    /**
     * 判断是否为成功状态
     * 
     * @return 是否成功
     */
    public boolean isSuccess() {
        return this == SUCCESS;
    }
    
    @Override
    public String toString() {
        return String.format("WeChatErrorCode{code=%d, message='%s'}", code, message);
    }
}