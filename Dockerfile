# Usar uma imagem base do OpenJDK
FROM openjdk:24-jdk-slim

# Definir o diretório de trabalho dentro do contêiner
WORKDIR /app

# Copiar os arquivos do projeto para o contêiner
COPY . .

# Construir o projeto usando Gradle
RUN ./gradlew bootJar

# Copiar o arquivo JAR gerado para o contêiner
RUN cp build/libs/*.jar app.jar

# Expor a porta que o Spring Boot usa (geralmente 8080)
EXPOSE 8080

# Comando para executar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]