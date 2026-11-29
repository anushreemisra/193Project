FROM eclipse-temurin:25-jre
WORKDIR /app
COPY DrinkLibrary.jar .
WORKDIR /data
CMD ["java", "-jar", "/app/DrinkLibrary.jar"]