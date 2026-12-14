
pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven'
    }

    stages {

        stage('SCM Synchronization') {
            steps {
                echo 'Source code checked out successfully'
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Performing static verification'
            }
        }

        stage('Compilation and Testing') {
            steps {
                bat 'mvn clean verify'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }
    }

    post {
        success {
            echo 'Build Successful!'
        }

        failure {
            echo 'Build Failed!'
        }
    }
}
