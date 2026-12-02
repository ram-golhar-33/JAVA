
FROM eclipse-temurin:21-jdk AS build

WORKDIR /workspace

COPY pom.xml ./
COPY src ./src

RUN apt-get update && apt-get install -y maven \
    && mvn -B -DskipTests package \
    && apt-get purge -y maven \
    && apt-get autoremove -y \
    && rm -rf /var/lib/apt/lists/*

FROM eclipse-temurin:21-jre

RUN addgroup --system spring && adduser --system --ingroup spring spring

WORKDIR /app

COPY --from=build --chown=spring:spring /workspace/target/student-microservice-*.jar app.jar

USER spring:spring

EXPOSE 8081

ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]
