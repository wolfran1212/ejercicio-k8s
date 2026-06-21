pipeline {

    agent any

    environment {
        IMAGE = "wolfran1212/ejercicio-k8s"
    }

    stages {

        stage('Build') {
            steps {
                sh './gradlew build'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t $IMAGE:latest .'
            }
        }

        stage('Docker Push') {
            steps {

                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub',
                        usernameVariable: 'USER',
                        passwordVariable: 'PASS'
                    )
                ]) {

                    sh '''
                    docker login \
                    -u $USER \
                    -p $PASS

                    docker push \
                    $IMAGE:latest
                    '''
                }
            }
        }
    }
}