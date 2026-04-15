FROM openjdk:21-jdk-slim
WORKDIR /app
COPY target/auction-system-1.0.0.jar ./auction-system.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "auction-system.jar"]
