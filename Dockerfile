# Usa una etapa de compilación (Build Stage) para generar el JAR
FROM eclipse-temurin:17-jdk-focal AS builder
WORKDIR /app

# Copia los archivos necesarios para Gradle
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
COPY src src

RUN chmod +x gradlew

# Compila la aplicación y genera el JAR ejecutable
# -x test salta los tests. bootJar es la tarea de Spring Boot para crear el ejecutable.
RUN ./gradlew bootJar -x test 

# Usa una imagen de ejecución (Runtime Stage) más pequeña (solo JRE)
FROM eclipse-temurin:17-jre-focal
WORKDIR /app

# Copia el JAR compilado de la etapa 'builder' a la etapa final
# Nota: El nombre del JAR debe ser exacto: [artifactId]-[version].jar
# Basado en tu pom.xml: finanzas-1.0.0.jar. Si usaste 'costos-rol', ajústalo.
COPY --from=builder /app/build/libs/finanzas-1.0.0.jar app.jar

# El puerto 8080 es el predeterminado de Spring Boot. Render mapea el tráfico aquí.
EXPOSE 8080

# Comando de inicio del contenedor
ENTRYPOINT ["java", "-jar", "app.jar"]