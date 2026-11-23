pipeline {
  agent any

  tools {
    // Configure a Maven installation named 'maven-3' under Manage Jenkins > Tools
    maven 'maven-3'
  }

  stages {
    stage('Build and test') {
      steps {
        sh 'mvn -B verify'
      }
    }

    stage('SonarQube analysis') {
      steps {
        // 'local-sonar' is the server name configured under Manage Jenkins > System > SonarQube servers.
        // It injects the server URL and the token credential; no secrets live in this file.
        withSonarQubeEnv('local-sonar') {
          sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=sonarsource-maven -Dsonar.projectName=sonarsource-maven'
        }
      }
    }

    stage('Quality Gate') {
      steps {
        // Needs the webhook from SonarQube back to Jenkins (Administration > Configuration > Webhooks)
        timeout(time: 5, unit: 'MINUTES') {
          waitForQualityGate abortPipeline: true
        }
      }
    }
  }
}
