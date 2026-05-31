#!/bin/bash

JBOSS_HOME="$(cd "$(dirname "$0")/wildfly-26.1.0.Final" && pwd)"
JAVA="/home/bigfloppa/.sdkman/candidates/java/17.0.19-tem/bin/java"
MODULES_JAR="$JBOSS_HOME/jboss-modules.jar"
LOG_DIR="$JBOSS_HOME/standalone/log"
CONFIG_DIR="$JBOSS_HOME/standalone/configuration"

mkdir -p "$LOG_DIR"

# Unset JAVA_TOOL_OPTIONS чтобы не было конфликтов
unset JAVA_TOOL_OPTIONS

exec "$JAVA" \
  "-D[Standalone]" \
  -server \
  -Xms64m -Xmx512m \
  -XX:MetaspaceSize=96M -XX:MaxMetaspaceSize=256m \
  -Djava.net.preferIPv4Stack=true \
  -Djboss.modules.system.pkgs=org.jboss.byteman \
  -Djava.awt.headless=true \
  -Djava.util.logging.manager=org.jboss.logmanager.LogManager \
  -Djava.security.manager=allow \
  -Djava.rmi.server.hostname=172.24.130.178 \
  --add-exports=java.desktop/sun.awt=ALL-UNNAMED \
  --add-exports=java.naming/com.sun.jndi.ldap=ALL-UNNAMED \
  --add-opens=java.base/java.lang=ALL-UNNAMED \
  --add-opens=java.base/java.lang.invoke=ALL-UNNAMED \
  --add-opens=java.base/java.lang.reflect=ALL-UNNAMED \
  --add-opens=java.base/java.io=ALL-UNNAMED \
  --add-opens=java.base/java.security=ALL-UNNAMED \
  --add-opens=java.base/java.util=ALL-UNNAMED \
  --add-opens=java.base/java.util.concurrent=ALL-UNNAMED \
  --add-opens=java.management/javax.management=ALL-UNNAMED \
  --add-opens=java.naming/javax.naming=ALL-UNNAMED \
  "-javaagent:$MODULES_JAR" \
  "-Dorg.jboss.boot.log.file=$LOG_DIR/server.log" \
  "-Dlogging.configuration=file:$CONFIG_DIR/logging.properties" \
  -jar "$MODULES_JAR" \
  -mp "$JBOSS_HOME/modules" \
  org.jboss.as.standalone \
  "-Djboss.home.dir=$JBOSS_HOME" \
  "-Djboss.server.base.dir=$JBOSS_HOME/standalone"
