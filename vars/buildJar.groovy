#!/bin/bash/env groovy
package vars

def call() {
    echo "building the application '${GIT_BRANCH}'"
    sh 'mvn package'
}