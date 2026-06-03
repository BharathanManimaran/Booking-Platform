# Step 1: Use an official Java runtime image to compile the application
FROM eclipse-temurin:17-jdk-jammy as builder
WORKDIR /app

# Copy all maven wrapper and source code files from your machine into the box
COPY . .

# Run the maven build command inside the box to generate your app jar file
RUN ./mvnw clean package -DskipTests

# Step 2: Create a lightweight box containing ONLY the runnable application
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

# Expose port 8080 so your local machine can talk to the backend
EXPOSE 8080

# The command that boots your Spring Boot app automatically
ENTRYPOINT ["java", "-jar", "app.jar"]
