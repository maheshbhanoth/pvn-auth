# 🏗️ Base image
FROM openjdk:17-jdk-slim

# 🗂️ Create app directory
WORKDIR /app

# 📦 Copy JAR file (adjust name if different)
COPY target/auth-service.jar auth-service.jar

# 🚀 Run the app
ENTRYPOINT ["java", "-jar", "auth-service.jar"]