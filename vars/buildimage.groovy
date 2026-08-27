#!/bin/bash/env groovy
package vars

def call(){
    echo "building the docker image..."
    withCredentials([usernamePassword(credentialsId: 'docker-credentials', passwordVariable: 'PASSWORD', usernameVariable: 'USERNAME')]) {
        sh 'docker build -t toheebuk/demo-app:jma-3.0 .'
        sh 'echo $PASSWORD | docker login -u $USERNAME --password-stdin'
        sh 'docker push toheebuk/demo-app:jma-3.0'
    }
}