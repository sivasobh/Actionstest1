# Java Web Application with Docker and Kubernetes

A complete production-ready Java web application that demonstrates best practices for building, testing, scanning, containerizing, and deploying applications to Kubernetes.

## Features

- ✅ **Spring Boot 3.x** - Modern Java web framework
- ✅ **Unit Tests** - Comprehensive test coverage with JUnit 5
- ✅ **Code Coverage** - JaCoCo integration for code coverage metrics
- ✅ **SonarQube Scanning** - Static code analysis and quality gates
- ✅ **Docker Containerization** - Multi-stage build for optimized images
- ✅ **Kubernetes Ready** - Helm charts for easy deployment
- ✅ **CI/CD Pipeline** - GitHub Actions for automated builds and deployments
- ✅ **Health Checks** - Liveness and readiness probes
- ✅ **Auto-scaling** - HPA configuration for dynamic scaling

## Project Structure

```
java-web-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── Application.java           # Main Spring Boot application
│   │   │   ├── controller/
│   │   │   │   └── HelloController.java   # REST endpoints
│   │   │   └── service/
│   │   │       └── GreetingService.java   # Business logic
│   │   └── resources/
│   │       └── application.properties     # Application configuration
│   └── test/
│       └── java/com/example/
│           ├── controller/
│           │   └── HelloControllerTest.java
│           └── service/
│               └── GreetingServiceTest.java
├── helm/                                  # Kubernetes Helm charts
│   ├── Chart.yaml
│   ├── values.yaml
│   └── templates/
│       ├── deployment.yaml
│       ├── service.yaml
│       ├── serviceaccount.yaml
│       ├── hpa.yaml
│       └── _helpers.tpl
├── .github/workflows/                     # GitHub Actions
│   ├── ci-cd.yml                         # Main CI/CD pipeline
│   └── manual-deploy.yml                 # Manual deployment workflow
├── Dockerfile                             # Docker build configuration
├── .dockerignore                          # Docker build context exclusions
├── pom.xml                               # Maven configuration
├── sonar-project.properties              # SonarQube configuration
└── README.md                             # This file
```

## Prerequisites

- Java 17 or higher
- Maven 3.8.0+
- Docker 20.10+
- Kubernetes 1.20+ cluster
- Helm 3.0+
- Git

## Building Locally

### Prerequisites Setup
```bash
# Install Java 17
# On macOS with Homebrew
brew install openjdk@17

# On Windows with Chocolatey
choco install openjdk17

# Install Maven
# On macOS
brew install maven

# On Windows
choco install maven
```

### Build the Application
```bash
# Clean build
mvn clean package

# Build without running tests
mvn clean package -DskipTests

# Build and run tests
mvn clean test

# Generate code coverage report
mvn clean test jacoco:report
```

### Run Unit Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=HelloControllerTest

# Run with coverage
mvn test jacoco:report
```

### Code Coverage Report
```bash
# Generate JaCoCo coverage report
mvn jacoco:report

# View the report (opens in browser)
# target/site/jacoco/index.html
```

## Docker Setup

### Build Docker Image

```bash
# Build image
docker build -t java-web-app:1.0.0 .

# Build with specific tag
docker build -t ghcr.io/yourusername/java-web-app:latest .
```

### Run Docker Container

```bash
# Run container
docker run -d \
  --name java-web-app \
  -p 8080:8080 \
  java-web-app:1.0.0

# Run with environment variables
docker run -d \
  --name java-web-app \
  -p 8080:8080 \
  -e JAVA_OPTS="-Xms512m -Xmx1024m" \
  java-web-app:1.0.0

# Check logs
docker logs -f java-web-app

# Stop container
docker stop java-web-app
```

### Verify Container Health

```bash
# Check if container is running
docker ps -a

# Check health status
docker inspect java-web-app | grep -A 5 "Health"

# Test application
curl http://localhost:8080/app/

# Test health endpoint
curl http://localhost:8080/app/health
```

## SonarQube Scanning

### Local SonarQube Setup

```bash
# Run SonarQube with Docker
docker run -d \
  --name sonarqube \
  -p 9000:9000 \
  sonarqube:latest

# Wait for initialization (1-2 minutes)
```

### Run Sonar Scan

```bash
# Scan with local SonarQube
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=java-web-app \
  -Dsonar.sources=src/main \
  -Dsonar.tests=src/test \
  -Dsonar.java.binaries=target/classes \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<your_sonar_token>

# With coverage
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=java-web-app \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=<your_sonar_token> \
  -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
```

## Kubernetes Deployment

### Prerequisites
```bash
# Verify Kubernetes cluster access
kubectl cluster-info

# Create namespace
kubectl create namespace java-web-app

# Verify namespace
kubectl get namespaces
```

### Deploy with Helm

```bash
# Add Helm repository (if using external repo)
helm repo add myrepo https://charts.example.com
helm repo update

# Install release
helm install java-web-app ./helm \
  --namespace java-web-app \
  --set image.repository=ghcr.io/yourusername/java-web-app \
  --set image.tag=latest \
  --set replicaCount=2

# Upgrade release
helm upgrade java-web-app ./helm \
  --namespace java-web-app \
  --set image.tag=v1.0.1

# View release status
helm status java-web-app -n java-web-app

# View release history
helm history java-web-app -n java-web-app

# Uninstall release
helm uninstall java-web-app -n java-web-app
```

### Verify Kubernetes Deployment

```bash
# Check deployments
kubectl get deployments -n java-web-app

# Check pods
kubectl get pods -n java-web-app

# Check services
kubectl get services -n java-web-app

# Check HPA status
kubectl get hpa -n java-web-app

# View pod logs
kubectl logs -n java-web-app -l app.kubernetes.io/name=java-web-app

# Port forward to access application
kubectl port-forward -n java-web-app \
  svc/java-web-app 8080:8080

# Test application
curl http://localhost:8080/app/
curl http://localhost:8080/app/hello?name=World
```

### Scaling

```bash
# Manual scaling
kubectl scale deployment java-web-app \
  --replicas=3 \
  -n java-web-app

# Check current replicas
kubectl get deployment java-web-app -n java-web-app -o wide

# View HPA metrics
kubectl get hpa java-web-app -n java-web-app
kubectl describe hpa java-web-app -n java-web-app
```

## GitHub Actions Workflows

### CI/CD Pipeline (ci-cd.yml)

Automatically triggered on:
- Push to `main` or `develop` branches
- Pull requests to `main` or `develop` branches

**Steps:**
1. **Build & Test** - Maven clean compile, unit tests
2. **Code Coverage** - JaCoCo report generation
3. **SonarQube Scan** - Static code analysis
4. **Docker Build & Push** - Build image and push to registry
5. **Kubernetes Deploy** - Deploy to cluster (only on main branch)
6. **Slack Notification** - Send status to Slack

### Manual Deployment (manual-deploy.yml)

Trigger manually with inputs:
- Environment selection (staging/production)
- Docker image tag
- Number of replicas

**Command to trigger:**
```bash
gh workflow run manual-deploy.yml \
  -f environment=production \
  -f image_tag=v1.0.0 \
  -f replicas=3
```

## Secrets Configuration

Add these secrets to your GitHub repository:

```
SONAR_HOST_URL         - SonarQube server URL (e.g., http://sonarqube.example.com)
SONAR_TOKEN            - SonarQube authentication token
KUBE_CONFIG            - Kubernetes config file (base64 encoded)
SLACK_WEBHOOK          - Slack webhook URL for notifications
```

### Setting Secrets:
```bash
# Using GitHub CLI
gh secret set SONAR_HOST_URL --body "http://sonarqube.example.com"
gh secret set SONAR_TOKEN --body "your_token_here"
gh secret set KUBE_CONFIG --body "$(cat ~/.kube/config | base64)"
gh secret set SLACK_WEBHOOK --body "https://hooks.slack.com/..."

# Or via GitHub UI: Settings → Secrets and variables → Actions → New repository secret
```

## API Endpoints

### Available Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/app/` | Welcome message |
| GET | `/app/hello` | Greeting with optional name parameter |
| GET | `/app/api/status` | Application status |
| POST | `/app/api/greet` | Send greeting message |
| GET | `/app/health` | Health check endpoint |
| GET | `/app/health/liveness` | Liveness probe |
| GET | `/app/health/readiness` | Readiness probe |

### Example Requests

```bash
# Welcome
curl http://localhost:8080/app/

# Greeting
curl http://localhost:8080/app/hello?name=John

# Status
curl http://localhost:8080/app/api/status

# Greet (POST)
curl -X POST http://localhost:8080/app/api/greet \
  -d "message=Hello%20World"

# Health
curl http://localhost:8080/app/health

# Metrics
curl http://localhost:8080/app/actuator/metrics
```

## Helm Chart Customization

### Override Values

```bash
# Use custom values file
helm install java-web-app ./helm \
  --namespace java-web-app \
  -f custom-values.yaml

# Override specific values
helm install java-web-app ./helm \
  --namespace java-web-app \
  --set replicaCount=3 \
  --set service.type=NodePort \
  --set image.tag=v2.0.0 \
  --set resources.requests.memory=512Mi
```

### Important Values

```yaml
# Number of replicas
replicaCount: 2

# Docker image configuration
image:
  repository: ghcr.io/yourusername/java-web-app
  tag: latest
  pullPolicy: IfNotPresent

# Service configuration
service:
  type: LoadBalancer
  port: 8080

# Resource limits
resources:
  limits:
    cpu: 500m
    memory: 512Mi
  requests:
    cpu: 250m
    memory: 256Mi

# Autoscaling
autoscaling:
  enabled: true
  minReplicas: 2
  maxReplicas: 5
  targetCPUUtilizationPercentage: 80
```

## Troubleshooting

### Common Issues

#### Pod not starting
```bash
# Check pod status
kubectl describe pod <pod-name> -n java-web-app

# Check pod logs
kubectl logs <pod-name> -n java-web-app

# Check events
kubectl get events -n java-web-app
```

#### Application not responding
```bash
# Check service endpoints
kubectl get endpoints -n java-web-app

# Check readiness probe
kubectl get pod <pod-name> -n java-web-app -o yaml | grep readinessProbe -A 10

# Port forward and test
kubectl port-forward <pod-name> 8080:8080 -n java-web-app
curl http://localhost:8080/app/health
```

#### Docker build issues
```bash
# Build with verbose output
docker build -t java-web-app:1.0.0 --progress=plain .

# Check image layers
docker history java-web-app:1.0.0
```

## Performance Optimization

### Memory Configuration
```bash
# In Dockerfile or deployment
JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"

# In Kubernetes values.yaml
env:
  - name: JAVA_OPTS
    value: "-Xms512m -Xmx1024m -XX:+UseG1GC"
```

### Caching Strategy
- Docker layer caching for faster builds
- JaCoCo cache in CI/CD
- Maven dependency caching in GitHub Actions

## Production Deployment Checklist

- [ ] Update `image.repository` in values.yaml with actual registry
- [ ] Configure resource limits appropriately
- [ ] Enable autoscaling with suitable thresholds
- [ ] Configure health checks properly
- [ ] Set up proper logging and monitoring
- [ ] Configure ingress if needed
- [ ] Enable RBAC policies
- [ ] Set up backup and disaster recovery
- [ ] Configure network policies
- [ ] Update documentation with actual endpoints

## Contributing

1. Create a feature branch
2. Make your changes
3. Write/update tests
4. Submit pull request
5. Wait for CI/CD pipeline to pass

## License

MIT License - see LICENSE file for details

## Support

For issues and questions:
- GitHub Issues: https://github.com/yourusername/java-web-app/issues
- Email: devops@example.com

## References

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Kubernetes Documentation](https://kubernetes.io/docs/)
- [Helm Documentation](https://helm.sh/docs/)
- [Docker Documentation](https://docs.docker.com/)
- [SonarQube Documentation](https://docs.sonarqube.org/)
- [GitHub Actions Documentation](https://docs.github.com/actions)

---

**Last Updated:** January 2026
**Version:** 1.0.0
