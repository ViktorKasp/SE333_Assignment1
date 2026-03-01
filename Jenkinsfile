pipeline { 
    agent any 
 
    tools { 
        maven 'Maven'   // Must match the name you configured in Global Tool Config 
        jdk   'JDK17'   // Must match the name you configured in Global Tool Config 
    } 
 
    stages { 
        stage('Checkout') { 
            steps { 
                // Jenkins checks out the repo automatically when using SCM, 
                // but this makes it explicit 
                checkout scm 
            } 
        } 
 
        stage('Build') { 
            steps { 
                // Compile source code; skip tests in this stage 
                sh 'mvn clean compile -DskipTests' 
            } 
        } 
 
        stage('Test') { 
            steps { 
                // Run all JUnit tests 
                sh 'mvn test' 
            } 
            post { 
                always { 
                    // Publish JUnit XML results so Jenkins shows pass/fail counts 
                    junit 'target/surefire-reports/*.xml' 
                } 
            } 
        } 
    } 
 
    post { 
        success { 
            echo 'Pipeline completed successfully!' 
} 
failure { 
echo 'Pipeline failed — check Console Output above.' 
        } 
    } 
} 
