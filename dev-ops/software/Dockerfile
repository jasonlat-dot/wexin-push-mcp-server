# 基础镜像，可以先执行 docker pull openjdk:17-jdk-slim
FROM openjdk:17-jdk-slim

# 作者
MAINTAINER jasonlat

# 配置
ENV PARAMS=""

# 时区
ENV TZ=PRC
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 添加应用
ADD ./wechat-push-mcp-server.jar /wechat-push-mcp-server.jar

ENTRYPOINT ["sh","-c","java -jar $JAVA_OPTS /wechat-push-mcp-server.jar $PARAMS"]