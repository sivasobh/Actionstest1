# Development Environment Setup & Guidelines

## IDE Configuration

### IntelliJ IDEA Setup
1. **Open Project**
   - File → Open → Select project root
   - Select "Maven" as framework when prompted

2. **Configure JDK**
   - File → Project Structure → Project
   - Set Project SDK to Java 17 (Download if needed)
   - Set Language level to 17

3. **Code Style**
   - File → Settings → Editor → Code Style
   - Scheme: Set to "Project"
   - Java → Imports: Organize to single imports
   - Java → Spaces: Set to 4 spaces (not tabs)

4. **Enable Inspections**
   - File → Settings → Editor → Inspections
   - Check all Java inspections
   - Enable SonarLint plugin (File → Settings → Plugins → SonarLint)

### VS Code Setup
1. **Install Extensions**
   - Extension Pack for Java (Microsoft)
   - Spring Boot Extension Pack (Pivotal Software)
   - Kubernetes (Microsoft)
   - Docker (Microsoft)
   - SonarLint (SonarSource)
   - Helm Intellisense

2. **settings.json Configuration**
   ```json
   {
     "[java]": {
       "editor.formatOnSave": true,
       "editor.defaultFormatter": "redhat.java",
       "editor.insertSpaces": true,
       "editor.tabSize": 4
     },
     "java.format.settings.url": ".vscode/eclipse-formatter.xml",
     "java.import.gradle.enabled": false,
     "java.import.maven.enabled": true
   }
   ```

## Local Development Workflow

### 1. Initial Setup
```bash
# Clone repository
git clone https://github.com/yourusername/java-web-app.git
cd java-web-app

# Verify Java installation
java -version        # Should be 17+
javac -version       # Should be 17+

# Verify Maven
mvn -version         # Should be 3.8.0+

# Install dependencies
mvn clean install
```

### 2. Running Locally

**Option A: Run with Spring Boot Maven Plugin**
```bash
mvn spring-boot:run
# Application accessible at http://localhost:8080/app/
```

**Option B: Build and Run JAR**
```bash
mvn clean package -DskipTests
java -jar target/java-web-app-1.0.0.jar
# Application accessible at http://localhost:8080/app/
```

**Option C: Run in IDE**
- Right-click `Application.java` → Run 'Application.main()'

### 3. Development Testing Cycle

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=UserControllerTest

# Run specific test method
mvn test -Dtest=UserControllerTest#testGetUser

# Run with coverage report
mvn clean test jacoco:report
# Open: target/site/jacoco/index.html
```

### 4. SonarQube Local Analysis

**Option A: Using Local SonarQube Server**
```bash
# Start SonarQube with Docker
docker run -d \
  --name sonarqube \
  -p 9000:9000 \
  sonarqube:latest

# Wait for startup (2-3 minutes)
# Default login: admin/admin

# Run analysis
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=java-web-app \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<admin_token>

# View results at http://localhost:9000
```

**Option B: Using SonarQube Cloud**
```bash
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=yourorg/java-web-app \
  -Dsonar.host.url=https://sonarcloud.io \
  -Dsonar.login=<your_token>
```

## Docker Local Testing

### Building Docker Image
```bash
# Build image
docker build -t java-web-app:local .

# Build with no cache (clean build)
docker build --no-cache -t java-web-app:local .

# Build with buildkit (faster, better caching)
DOCKER_BUILDKIT=1 docker build -t java-web-app:local .
```

### Running Docker Container
```bash
# Run container
docker run -d \
  --name java-web-app \
  -p 8080:8080 \
  java-web-app:local

# Run with environment variables
docker run -d \
  --name java-web-app \
  -p 8080:8080 \
  -e JAVA_OPTS="-Xms512m -Xmx1024m" \
  java-web-app:local

# Run interactively (see logs)
docker run --rm \
  -p 8080:8080 \
  java-web-app:local

# Check container status
docker ps -a

# View container logs
docker logs java-web-app
docker logs -f java-web-app    # Follow logs

# Stop container
docker stop java-web-app

# Remove container
docker rm java-web-app
```

### Testing Docker Application
```bash
# Test health endpoint
curl http://localhost:8080/app/health

# Test main endpoint
curl http://localhost:8080/app/

# Test with parameters
curl "http://localhost:8080/app/hello?name=Docker"

# Test POST endpoint
curl -X POST http://localhost:8080/app/api/greet \
  -d "message=Hello%20Docker"
```

## Kubernetes Local Testing

### Using Minikube (Recommended for Development)

```bash
# Install Minikube
# macOS: brew install minikube
# Windows: choco install minikube
# Linux: curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-linux-amd64

# Start Minikube cluster
minikube start --cpus=4 --memory=8192

# Verify cluster
kubectl cluster-info
kubectl get nodes

# Configure image registry (use local Docker images)
eval $(minikube docker-env)
docker build -t java-web-app:local .

# Deploy with Helm
helm install java-web-app ./helm \
  -n java-web-app \
  --create-namespace \
  --set image.repository=java-web-app \
  --set image.tag=local \
  --set image.pullPolicy=Never

# Access service
minikube service java-web-app -n java-web-app

# View dashboard
minikube dashboard

# Stop cluster
minikube stop

# Delete cluster
minikube delete
```

### Using Docker Desktop Kubernetes

```bash
# Enable Kubernetes in Docker Desktop
# Settings → Kubernetes → Enable Kubernetes

# Verify connection
kubectl cluster-info

# Create namespace
kubectl create namespace java-web-app

# Build image (available to Docker Desktop)
docker build -t java-web-app:local .

# Deploy with Helm
helm install java-web-app ./helm \
  -n java-web-app \
  --set image.repository=java-web-app \
  --set image.tag=local \
  --set image.pullPolicy=IfNotPresent

# Check status
kubectl get all -n java-web-app

# Port forward
kubectl port-forward -n java-web-app svc/java-web-app 8080:8080

# Access at http://localhost:8080/app/
```

## Debugging

### Maven Build Debugging
```bash
# Verbose output
mvn -X clean package

# Skip tests but show compilation
mvn -DskipTests clean compile

# Show dependency tree
mvn dependency:tree

# Find dependency conflicts
mvn dependency:tree -Dverbose | grep -A 5 omitted
```

### Test Debugging in IDE

**IntelliJ IDEA:**
1. Right-click test method → Debug 'TestName'
2. Set breakpoints
3. Step through code
4. View variables in Debug panel

**VS Code:**
1. Install "Test Runner for Java" extension
2. Click "Debug" above test method
3. Set breakpoints
4. Step through code

### Docker Debugging
```bash
# Execute command in running container
docker exec -it java-web-app /bin/bash

# View container resource usage
docker stats java-web-app

# Inspect container details
docker inspect java-web-app
```

### Kubernetes Debugging
```bash
# Get pod details
kubectl describe pod <pod-name> -n java-web-app

# View pod logs
kubectl logs <pod-name> -n java-web-app

# Follow logs (like tail -f)
kubectl logs -f <pod-name> -n java-web-app

# Execute command in pod
kubectl exec -it <pod-name> -n java-web-app -- /bin/bash

# Port forward for local debugging
kubectl port-forward <pod-name> 8080:8080 -n java-web-app

# Get pod YAML configuration
kubectl get pod <pod-name> -n java-web-app -o yaml

# Check pod events
kubectl describe pod <pod-name> -n java-web-app | grep Events -A 10
```

## Database Setup (Optional - For Future Development)

### PostgreSQL with Docker
```bash
# Run PostgreSQL
docker run -d \
  --name postgres \
  -e POSTGRES_DB=java_web_app \
  -e POSTGRES_USER=admin \
  -e POSTGRES_PASSWORD=password \
  -p 5432:5432 \
  postgres:15

# Add to pom.xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.6.0</version>
</dependency>

# Update application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/java_web_app
spring.datasource.username=admin
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update
```

## Performance Profiling

### JVM Profiling
```bash
# Run with JFR (Java Flight Recorder)
java -XX:+UnlockCommercialFeatures \
  -XX:+FlightRecorder \
  -XX:StartFlightRecording=filename=app.jfr \
  -jar target/java-web-app-1.0.0.jar

# Stop recording
# Press Ctrl+C

# Analyze with JDK Mission Control
jmc
```

### Load Testing
```bash
# Using Apache Bench
ab -n 1000 -c 10 http://localhost:8080/app/

# Using Apache JMeter
jmeter -t test-plan.jmx

# Using wrk
wrk -t4 -c100 -d30s http://localhost:8080/app/
```

## Git Workflow

### Feature Development
```bash
# Create feature branch
git checkout -b feature/my-feature

# Make changes and test
mvn clean package

# Commit changes
git add .
git commit -m "feat: add new feature"

# Push to remote
git push -u origin feature/my-feature

# Create Pull Request on GitHub
# Wait for CI/CD to pass
# Request review
# Merge to main/develop
```

### Hotfix for Production
```bash
# Create hotfix from main
git checkout -b hotfix/critical-issue main

# Fix issue and test
mvn clean package

# Commit
git commit -m "fix: critical production issue"

# Push
git push -u origin hotfix/critical-issue

# Create PR, review, and merge
```

## Environment Variables Reference

### Development
```bash
export JAVA_HOME=/path/to/java17
export MAVEN_HOME=/path/to/maven
export PATH=$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH
```

### Spring Boot
```bash
export SERVER_PORT=8080
export LOGGING_LEVEL_ROOT=INFO
export LOGGING_LEVEL_COM_EXAMPLE=DEBUG
```

### SonarQube
```bash
export SONAR_HOST_URL=http://localhost:9000
export SONAR_TOKEN=your_token_here
```

### Kubernetes
```bash
export KUBECONFIG=~/.kube/config
export HELM_HOME=~/.helm
```

## Pre-Commit Checklist

Before pushing code:
```bash
# 1. Run full build
mvn clean package

# 2. Check code coverage
mvn jacoco:report
open target/site/jacoco/index.html  # macOS
# or open in browser on Windows/Linux

# 3. Run SonarQube analysis
mvn sonar:sonar

# 4. Test Docker build
docker build -t java-web-app:test .

# 5. Review changes
git diff

# 6. Verify only intended files changed
git status

# 7. Commit
git add .
git commit -m "type: description"

# 8. Push
git push
```

## Troubleshooting Common Issues

### Java Version Issues
```bash
# Check installed versions
java -version
which java

# If wrong version
# macOS: brew switch java <version>
# Windows: Set JAVA_HOME environment variable
# Linux: update-alternatives --config java
```

### Maven Issues
```bash
# Clear local repository
rm -rf ~/.m2/repository

# Rebuild
mvn clean install -DskipTests
```

### Docker Issues
```bash
# Remove dangling images
docker image prune

# Remove all images
docker system prune -a

# Rebuild from scratch
docker build --no-cache -t java-web-app:latest .
```

### Kubernetes Issues
```bash
# Reset Minikube
minikube delete
minikube start

# Check Helm releases
helm list -n java-web-app

# Debug Helm deployment
helm get values java-web-app -n java-web-app
helm get manifest java-web-app -n java-web-app
```

---

**Last Updated:** January 2026  
**Maintainers:** DevOps Team
