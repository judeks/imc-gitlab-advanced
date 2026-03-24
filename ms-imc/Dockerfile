FROM eclipse-temurin:21-jdk
WORKDIR /app
#Adjust for your build output path
COPY target/*.jar ms-imc.jar 
ENTRYPOINT ["java", "-jar", "ms-imc.jar"]