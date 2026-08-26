#!/bin/bash/env groovy
package vars

def call() {
 echo 'building the application...'
    sh 'mvn package'
}
