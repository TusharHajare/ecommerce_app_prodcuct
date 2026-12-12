#  Base Image
FROM eclipse-temurin

# Working Directory - In that image where to store
WORKDIR /app

# Copy file
COPY target/product_service-0.0.1-SNAPSHOT.jar app.jar

# EXPOSE port - container listening to this port of the request
EXPOSE 8081

#Entry Point  - where to start the application
# "java jar app.jar"
ENTRYPOINT ["java", "-jar","app.jar"]

# And IMP 2 commands: 1. Docker build -t docker-demo:1.1 .  -> create a image with the given name
# 2. Docker run docker-demo:1.1  -->run the container that contains image
# Docker container prune  -> remove all the containers