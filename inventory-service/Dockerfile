FROM openjdk:17-jdk-slim
WORKDIR /app
COPY build/libs/inventory-service.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]