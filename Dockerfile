# === STAGE 1: Build ===
FROM maven:3.9.2-eclipse-temurin-17 AS build
WORKDIR /app

# Copia pom.xml e baixa dependências para cache
COPY pom.xml .
RUN mvn dependency:go-offline

# Copia o código fonte
COPY src ./src

# Build do JAR (pula testes para agilizar)
RUN mvn clean package -DskipTests

# === STAGE 2: Runtime ===
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copia o JAR do build
COPY --from=build /app/target/*.jar app.jar

# Expõe a porta que a aplicação vai rodar
EXPOSE 8080

# Comando para rodar a aplicação
CMD ["java", "-jar", "app.jar"]