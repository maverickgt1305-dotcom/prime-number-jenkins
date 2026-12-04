
pipeline {
    agent any

    stages {

        stage('SCM Synchronization') {
            steps {
                echo 'Getting latest code from GitHub'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Validating Maven project'
                bat 'mvn validate'
            }
        }

        stage('Compilation and Testing') {
            steps {
                echo 'Compiling and testing Prime Number program'
                bat 'mvn clean package'
            }

            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        success {
            echo 'Prime Number project build successful!'
        }

        failure {
            echo 'Build failed. Check console output.'
        }
    }
}
