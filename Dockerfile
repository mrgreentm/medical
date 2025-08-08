# Usa a imagem oficial do JDK para build
FROM eclipse-temurin:21-jdk AS builder

# Cria diretório de trabalho
WORKDIR /app

# Copia arquivos do projeto
COPY . .

# Gera o .jar com Maven
RUN ./mvnw clean package -DskipTests

# Imagem final com JRE
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copia o JAR da imagem anterior
COPY --from=builder /app/target/*.jar app.jar

# Expõe a porta padrão do Spring Boot
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]
