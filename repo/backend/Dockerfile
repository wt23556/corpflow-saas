FROM maven:3.8.6-eclipse-temurin-17 AS build
WORKDIR /app

# 单独复制 pom.xml，利用层缓存
# 只有 pom.xml 变化时才重新下载依赖
COPY pom.xml .
RUN mvn dependency:go-offline -B

# 再复制源码编译
COPY src ./src
RUN mvn package -DskipTests -B

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 9000
ENTRYPOINT ["java", "-jar", "app.jar"]