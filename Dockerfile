#Build stage
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B clean package -DskipTests

#Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app

# Cria usuário sem privilégios administrativos
RUN groupadd -r appgroup && \
    useradd -r -g appgroup appuser

COPY --from=build --chown=appuser:appgroup \
    /app/target/*.jar app.jar

USER appuser
EXPOSE 8080
CMD [ "java", "-jar", "app.jar" ]