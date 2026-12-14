def call() {
    stage ('Build using the shared library') {
        sh 'mvn clean package'
    }
}