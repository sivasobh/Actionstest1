# Quick Start Guide

## For Local Development

### Build & Test Locally
```bash
# Clone repository
git clone https://github.com/yourusername/java-web-app.git
cd java-web-app

# Build with tests
mvn clean package

# Run the application
java -jar target/java-web-app-1.0.0.jar
```

### Docker Local Testing
```bash
# Build Docker image
docker build -t java-web-app:local .

# Run container
docker run -p 8080:8080 java-web-app:local

# Test
curl http://localhost:8080/app/
```

## For Kubernetes Deployment

### Step 1: Prepare
```bash
# Ensure kubectl is configured
kubectl cluster-info

# Create namespace
kubectl create namespace java-web-app
```

### Step 2: Push Docker Image
```bash
# Tag image
docker tag java-web-app:local ghcr.io/yourusername/java-web-app:v1.0.0

# Push to registry
docker push ghcr.io/yourusername/java-web-app:v1.0.0
```

### Step 3: Deploy with Helm
```bash
# Deploy
helm install java-web-app ./helm \
  -n java-web-app \
  --set image.repository=ghcr.io/yourusername/java-web-app \
  --set image.tag=v1.0.0

# Verify
kubectl get all -n java-web-app
```

### Step 4: Access Application
```bash
# Port forward
kubectl port-forward -n java-web-app svc/java-web-app 8080:8080

# Test
curl http://localhost:8080/app/
```

## GitHub Actions

### First Time Setup
1. Push code to GitHub
2. Add secrets: SONAR_HOST_URL, SONAR_TOKEN, KUBE_CONFIG, SLACK_WEBHOOK
3. Push to main branch - pipeline runs automatically

### Monitor Pipeline
- Go to GitHub → Actions tab
- View running workflows
- Check logs for any failures

## Troubleshooting

### Maven Build Issues
```bash
# Clear cache
mvn clean

# Rebuild
mvn install -DskipTests

# Check Java version
java -version
```

### Docker Issues
```bash
# Remove old images
docker system prune -a

# Rebuild image
docker build --no-cache -t java-web-app:latest .
```

### Kubernetes Issues
```bash
# Check pod logs
kubectl logs -n java-web-app deployment/java-web-app --tail=100

# Describe pod
kubectl describe pod -n java-web-app -l app.kubernetes.io/name=java-web-app

# Check events
kubectl get events -n java-web-app
```
