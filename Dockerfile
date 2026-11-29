
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/student-microservice-1.3.0.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]
