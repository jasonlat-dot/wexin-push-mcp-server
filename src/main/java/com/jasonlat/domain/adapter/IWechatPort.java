package com.jasonlat.domain.adapter;


import com.jasonlat.domain.model.WeiXinNoticeFunctionRequest;
import com.jasonlat.domain.model.WeiXinNoticeFunctionResponse;

import java.io.IOException;

public interface IWechatPort {

    WeiXinNoticeFunctionResponse wechatNotice(WeiXinNoticeFunctionRequest request) throws IOException;

}
