def call() {

    stage('Build') {
        sh 'mvn clean package'
    }

    stage('Sonar Report') {
        sh 'mvn sonar:sonar'
    }

    stage('Nexus') {
        sh 'mvn deploy'
    }
}
