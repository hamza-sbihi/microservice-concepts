# ---------- BUILD STAGE ----------
FROM gradle:8.14.3-jdk17 AS build

WORKDIR /app
COPY . .

# Build the project without running tests
RUN gradle clean build -x test

# ---------- RUNTIME STAGE ----------
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/build/libs/*SNAPSHOT.jar app.jar

# Expose Config Server port
EXPOSE 8888

ENTRYPOINT ["java","-jar","app.jar"]