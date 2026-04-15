pipeline {
  agent any

  stages {
    stage('Clone') {
      steps {
        echo 'Source code is checked out by Jenkins automatically.'
      }
    }
    stage('Build') {
      steps {
        sh 'mvn clean install'
      }
    }
    stage('Test') {
      steps {
        sh 'mvn test'
      }
    }
  }
}
