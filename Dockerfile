# Build Stage using Azul Zulu JDK 8
FROM azul/zulu-openjdk-alpine:8-jdk AS build
WORKDIR /app

# Copy Maven wrapper & project files
COPY pom.xml mvnw ./
COPY .mvn .mvn
COPY src ./src

# Make wrapper executable and build the JAR
RUN chmod +x ./mvnw && ./mvnw clean package -DskipTests

# Run Stage using Azul Zulu JRE 8
FROM azul/zulu-openjdk-alpine:8-jre
WORKDIR /app

# Copy compiled JAR from build stage
COPY --from=build /app/target/chat-ai-0.0.1-SNAPSHOT.jar app.jar

# Render assigns dynamic ports via PORT env variable, defaulting to 8080
ENV PORT=8080
EXPOSE 8080

# Run with low-memory optimizations for free tier (512MB RAM)
ENTRYPOINT ["java", "-Xmx350m", "-XX:+UseSerialGC", "-jar", "app.jar"]