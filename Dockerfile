# Build Stage using Azul Zulu OpenJDK 8
FROM azul/zulu-openjdk-alpine:8 AS build
WORKDIR /app

# Copy Maven wrapper & project files
COPY pom.xml mvnw ./
COPY .mvn .mvn
COPY src ./src

# Make wrapper executable and build the JAR
RUN chmod +x ./mvnw && ./mvnw clean package -DskipTests

# Run Stage using Azul Zulu OpenJDK 8 (Alpine base)
FROM azul/zulu-openjdk-alpine:8-jre
WORKDIR /app

# Copy compiled JAR from build stage
COPY --from=build /app/target/*.jar app.jar

ENV PORT=8080
EXPOSE 8080

ENTRYPOINT ["java", "-Xmx350m", "-XX:+UseSerialGC", "-jar", "app.jar"]