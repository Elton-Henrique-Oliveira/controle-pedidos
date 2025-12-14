# Multi-stage Dockerfile for controle-webhooks
# Build stage (use alpine to reduce size)
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /home/gradle/project

# Necessário para o Gradle wrapper no Alpine
RUN apk add --no-cache bash unzip

# Use a dedicated gradle user home to cache dependencies between builds
ENV GRADLE_USER_HOME=/home/gradle/.gradle

# 1) Copy only the Gradle wrapper and build files to leverage Docker layer caching for dependencies
COPY gradlew gradlew
COPY gradle gradle
COPY build.gradle.kts settings.gradle.kts ./

# Ensure wrapper is executable and download dependencies (this layer will be reused if build files don't change)
RUN chmod +x ./gradlew && ./gradlew --no-daemon dependencies || true

# 2) Copy the rest of the source and build the application
COPY . .
RUN chmod +x ./gradlew && ./gradlew bootJar --no-daemon

# Run stage (alpine JRE for smaller image)
FROM eclipse-temurin:21-jre-alpine
ENV JAVA_TOOL_OPTIONS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0 -XX:InitialRAMPercentage=50.0 -XX:+AlwaysActAsServerClassMachine"
WORKDIR /app
COPY --from=builder /home/gradle/project/build/libs/*.jar app.jar
EXPOSE 8082
USER 10001
ENTRYPOINT ["java","-jar","/app/app.jar"]
