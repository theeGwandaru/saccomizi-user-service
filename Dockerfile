FROM openjdk:21-jdk
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} UserServiceApplication.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "UserServiceApplication.jar"]