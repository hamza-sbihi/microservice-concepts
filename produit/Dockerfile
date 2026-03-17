# ---------- BUILD STAGE ----------
FROM gradle:8.14.3-jdk17 AS build

WORKDIR /app
COPY . .

RUN gradle clean build -x test


# ---------- RUNTIME STAGE ----------
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY --from=build /app/build/libs/*SNAPSHOT.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","app.jar"]