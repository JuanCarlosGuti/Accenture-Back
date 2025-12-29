#!/bin/sh
# Maven Wrapper script for Unix-like systems

# Determine the project base directory
if [ -z "$MAVEN_BASEDIR" ]; then
  MAVEN_BASEDIR=$(cd "$(dirname "$0")" && pwd -P)
fi

# Download Maven wrapper JAR if it doesn't exist
WRAPPER_JAR="$MAVEN_BASEDIR/.mvn/wrapper/maven-wrapper.jar"
if [ ! -f "$WRAPPER_JAR" ]; then
  echo "Downloading Maven wrapper..."
  mkdir -p "$MAVEN_BASEDIR/.mvn/wrapper"
  
  # Try to download using curl or wget
  if command -v curl > /dev/null 2>&1; then
    curl -sL -o "$WRAPPER_JAR" "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
  elif command -v wget > /dev/null 2>&1; then
    wget -q -O "$WRAPPER_JAR" "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
  else
    echo "Error: Neither curl nor wget found. Please install one of them."
    exit 1
  fi
fi

# Find Java
if [ -n "$JAVA_HOME" ]; then
  JAVA_CMD="$JAVA_HOME/bin/java"
else
  JAVA_CMD="java"
fi

# Check if Java is available
if ! command -v "$JAVA_CMD" > /dev/null 2>&1; then
  echo "Error: JAVA_HOME is not set and java is not in PATH."
  exit 1
fi

# Run Maven
exec "$JAVA_CMD" \
  -classpath "$WRAPPER_JAR" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"
