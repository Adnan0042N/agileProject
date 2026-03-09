pipeline {
    agent any
    
    stages {
        stage('Compile') {
            steps {
                bat 'mvn compile'  // Use 'bat' for Windows
            }
        }
        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
        stage('Build') {
            steps {
                bat 'mvn clean install'
            }
        }
    }
    
    post {
        always {
            archiveArtifacts artifacts: 'target/*.jar', allowEmptyArchive: true
        }
    }
}
