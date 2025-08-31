# Build da aplicação
# Use uma imagem com o JDK e Maven para compilar o projeto
FROM maven:3.9-eclipse-temurin-21 AS build

# Define o diretório de trabalho dentro do container
WORKDIR /app

# Copia os arquivos de configuração do Maven e as dependências
COPY pom.xml .
COPY src ./src

# Compila o projeto
RUN mvn clean package -DskipTests

# Estágio 2: Execução da aplicação
# Use uma imagem leve com apenas o JRE para a execução
FROM eclipse-temurin:21-jre-alpine

# Define o diretório de trabalho
WORKDIR /app

# Copia o arquivo JAR do estágio de build
COPY --from=build /app/target/*.jar .

# Define o comando que será executado quando o container iniciar
ENTRYPOINT ["java", "-jar", "/app/password-generator-0.0.1-SNAPSHOT.jar"]