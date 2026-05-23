SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" &>/dev/null && pwd)"   

java -jar ${SCRIPT_DIR}/target/cli-1.0.0-SNAPSHOT-jar-with-dependencies.jar $*