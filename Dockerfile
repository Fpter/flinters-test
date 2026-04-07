# Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests clean compile

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/classes ./target/classes
ENTRYPOINT ["java", "-cp", "target/classes", "org.example.Main"]
CMD ["--input", "/data/ad_data.csv", "--output", "/data/results/"]
