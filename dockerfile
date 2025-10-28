# Etapa 1: Construir la aplicación con Maven y Quarkus
FROM quay.io/quarkus/ubi-quarkus-mandrel:22.3-java17 AS build
WORKDIR /app
COPY . .
RUN ./mvnw package -DskipTests

# Etapa 2: Ejecutar la aplicación en una imagen más liviana
FROM eclipse-temurin:17-jre
WORKDIR /work/
COPY --from=build /app/target/quarkus-app /work/
EXPOSE 8080
CMD ["java", "-jar", "quarkus-run.jar"]