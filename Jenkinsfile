pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven'
    }

    stages {
        stage('Build') {
            steps {
                echo 'Building Spring Boot jar'
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Running Spring Boot app'
                sh '''
                  pkill -f "java -jar" || true
                  nohup java -jar target/*.jar > app.log 2>&1 &
                '''
            }
        }
    }

    post {
        success {
            echo 'Deployment SUCCESS!'
        }
        failure {
            echo 'Deployment FAILED!'
        }
    }
}