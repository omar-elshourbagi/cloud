pipeline {
    agent any

    tools {
        // Make sure this JDK and Maven installation names exist on your Jenkins server
        jdk 'jdk17'
        maven 'maven-3'
    }

    stages {
        stage('Checkout') {
            steps {
                // Pull code from the configured git repository
                checkout scm
            }
        }

        stage('Build & Test') {
            steps {
                bat "mvn -B clean test"
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}


