# ---------- Build Stage ----------
# Usamos una imagen con el JDK completo para compilar
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# 1. Copiar solo los archivos de configuración de Gradle
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle

# 2. Descargar las dependencias. Docker creará una capa de caché aquí.
# Esta capa solo se reconstruirá si cambias el archivo 'build.gradle'.
RUN ./gradlew dependencies --no-daemon

# 3. Copiar el código fuente de la aplicación
COPY src ./src

# 4. Construir el JAR. Este paso reutilizará las dependencias ya descargadas.
RUN ./gradlew bootJar --no-daemon

# ---------- Run Stage ----------
# Usamos una imagen solo con el JRE, que es más ligera y segura
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copiar solo el JAR compilado desde la fase de construcción
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]