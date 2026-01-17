# Build stage
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy pom.xml
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Final stage
FROM tomcat:10-jdk17

# Set environment variables
ENV TOMCAT_HOME=/usr/local/tomcat \
    JAVA_OPTS="-Xms512m -Xmx1024m"

# Remove default webapps
RUN rm -rf $TOMCAT_HOME/webapps/* $TOMCAT_HOME/webapps.dist

# Copy built WAR from builder stage
COPY --from=builder /app/target/*.war $TOMCAT_HOME/webapps/app.war

# Add health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD curl -f http://localhost:8080/app/health || exit 1

# Expose port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
