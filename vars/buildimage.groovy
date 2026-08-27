#!/bin/bash/env groov
def call(string imageName) {
    echo "building the docker image..."
    withCredentials([usernamePassword(credentialsId: 'docker-credentials', passwordVariable: 'PASSWORD', usernameVariable: 'USERNAME')]) {
        sh "docker build -t $imageName."
        sh 'echo $PASSWORD | docker login -u $USERNAME --password-stdin'
        sh "docker push $imageName"
    }
}