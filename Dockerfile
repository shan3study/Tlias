# ============================================================
# Tlias 后端服务 Docker 镜像构建文件
# 构建方式：docker build -t tlias-app .
# ============================================================

# 第一阶段：构建（可选，如果已在本地执行过 mvn package 可跳过）
# 这里采用「预构建 jar + 轻量运行镜像」方式，构建速度更快
FROM eclipse-temurin:21-jre

# 维护者信息
LABEL maintainer="zhongshan" \
      description="Tlias 智能学习辅助系统 - 后端服务"

# 设置工作目录
WORKDIR /app

# 时区设置为东八区，避免日志时间与业务时间不一致
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 复制已构建好的 jar 包
# 注意：需先在宿主机执行 mvn clean package -DskipTests 生成 target/*.jar
COPY tlias-web-projectment/target/tlias-web-projectment.jar app.jar

# 暴露服务端口（仅声明，实际映射在 docker-compose.yml 中配置）
EXPOSE 8080

# 启动参数
# -Dfile.encoding=UTF-8  解决中文乱码
# -Duser.timezone        强制使用东八区
ENTRYPOINT ["java", \
            "-Dfile.encoding=UTF-8", \
            "-Duser.timezone=Asia/Shanghai", \
            "-jar", "app.jar"]