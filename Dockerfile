# Dockerfile
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /workspace

# copy only pom first for better build cache
COPY pom.xml .
COPY src ./src
RUN mvn -DskipTests clean package

FROM eclipse-temurin:21-jre

WORKDIR /app

RUN groupadd -g 1001 doodleuser && \
    useradd -u 1001 -g doodleuser -m -s /bin/bash doodleuser

COPY --from=build /workspace/target/*.jar /app/app.jar
RUN chown -R doodleuser:doodleuser /app

USER doodleuser

EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]


# Build and run (for reference):
# docker build -t doodle-mini:latest .
# docker run --rm -p 8080:8080 doodle-mini:latest