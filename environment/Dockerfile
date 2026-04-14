# 基础镜像
FROM ubuntu:22.04

# 设置工作目录
WORKDIR /app

# 设置非交互式安装
ENV DEBIAN_FRONTEND=noninteractive
ENV TZ=Asia/Shanghai

# 安装基础系统依赖和开发环境
RUN apt-get update && apt-get install -y --no-install-recommends \
    tzdata \
    tmux \
    git \
    curl \
    wget \
    vim \
    build-essential \
    ca-certificates \
    lsb-release \
    gnupg \
    software-properties-common \
    # 安装 OpenJDK 17
    openjdk-17-jdk \
    openjdk-17-jre \
    # 安装 Maven
    maven \
    # 安装 Python3 和 pip
    python3 \
    python3-pip \
    python3-dev \
    && rm -rf /var/lib/apt/lists/*

# 安装 Node.js 18.x 和 npm
RUN curl -fsSL https://deb.nodesource.com/setup_18.x | bash - \
    && apt-get install -y nodejs \
    && rm -rf /var/lib/apt/lists/*

# 安装 Docker CLI (用于 Docker-in-Docker 或连接宿主机 Docker)
RUN install -m 0755 -d /etc/apt/keyrings \
    && curl -fsSL https://download.docker.com/linux/ubuntu/gpg | gpg --dearmor -o /etc/apt/keyrings/docker.gpg \
    && chmod a+r /etc/apt/keyrings/docker.gpg \
    && echo \
    "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.gpg] https://download.docker.com/linux/ubuntu \
    $(lsb_release -cs) stable" | tee /etc/apt/sources.list.d/docker.list > /dev/null \
    && apt-get update && apt-get install -y --no-install-recommends \
    docker-ce-cli \
    docker-compose-plugin \
    && rm -rf /var/lib/apt/lists/*

# 设置 JAVA 环境变量
ENV JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
ENV PATH=$JAVA_HOME/bin:$PATH

# 设置 Maven 环境变量
ENV MAVEN_HOME=/usr/share/maven
ENV PATH=$MAVEN_HOME/bin:$PATH

# 安装常用 Python 工具
RUN pip3 install --no-cache-dir --upgrade pip setuptools wheel

# 设置时区
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 验证环境安装
RUN java -version \
    && javac -version \
    && mvn -version \
    && node -v \
    && npm -v \
    && docker --version \
    && python3 --version \
    && pip3 --version \
    && git --version

# 容器启动命令
CMD ["/bin/bash"]
