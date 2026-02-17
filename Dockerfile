# ---- build stage ----
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests clean package

# ---- runtime stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN mkdir -p /var/log/app
COPY --from=build /app/target/spring-agent-demo-0.1.0.jar app.jar
EXPOSE 8080
ENV LOG_FILE=/var/log/app/app.log
ENTRYPOINT ["java","-jar","/app/app.jar"]
