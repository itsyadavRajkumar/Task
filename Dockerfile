FROM openjdk:17-ea
EXPOSE 8080
ADD target/task-app.jar task-app.jar
ENTRYPOINT ["java", "-jar", "task-app.jar"]

# docker run -d -p 8080:8080 task-app.jar
# docker build -t task-app.jar .