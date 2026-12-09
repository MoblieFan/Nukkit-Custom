cd /home/projects/bedrock/nukkit
./gradlew clean shadowJar 2>&1 | tee server.log | grep -E "error:|BUILD"