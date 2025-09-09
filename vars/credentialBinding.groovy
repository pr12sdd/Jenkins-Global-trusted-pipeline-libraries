def call(){
     withCredentials([usernamePassword('credentialsId':"DockerHubCred",usernameVariable:"dockerHubUser",passwordVariable:"dockerHubPass")]){
                    sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPass}"
                    sh "docker image tag notesapp:latest ${env.dockerHubUser}/notesapp:latest"
                    sh "docker push ${env.dockerHubUser}/notesapp:latest"
                }
}
