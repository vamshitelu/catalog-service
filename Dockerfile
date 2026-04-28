FROM eclipse-temurin:21 as builder
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/catalog-service-*.jar catalog.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar", "catalog.jar"]
