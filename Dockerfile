FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/poliza-api.jar poliza-api.jar
ENTRYPOINT ["java","-jar","/app/poliza-api.jar"]