#!/bin/bash
# Настраивает PostgreSQL datasource в работающем WildFly
# Запускать ПОСЛЕ start-wildfly.sh

JBOSS_HOME="$(cd "$(dirname "$0")/wildfly-26.1.0.Final" && pwd)"
CLI="$JBOSS_HOME/bin/jboss-cli.sh"
JAVA_HOME_="/home/bigfloppa/.sdkman/candidates/java/17.0.19-tem"

export JAVA_HOME="$JAVA_HOME_"
export PATH="$JAVA_HOME/bin:$PATH"

echo "Ждём запуска WildFly..."
for i in $(seq 1 30); do
  "$CLI" -c "ls /deployment" > /dev/null 2>&1 && break
  sleep 2
done

echo "Настраиваем datasource..."
"$CLI" -c << 'EOF'
/subsystem=datasources/jdbc-driver=postgresql:add( \
    driver-name="postgresql", \
    driver-module-name="org.postgresql", \
    driver-class-name=org.postgresql.Driver, \
    driver-xa-datasource-class-name=org.postgresql.xa.PGXADataSource \
)

/subsystem=datasources/data-source=MyPostgresDS:add( \
    jndi-name="java:/jboss/datasources/MyPostgresDS", \
    enabled=true, \
    connection-url="jdbc:postgresql://localhost:5432/web3", \
    driver-name="postgresql", \
    user-name="admin", \
    password="admin" \
)

:reload
EOF

echo "Готово! Datasource MyPostgresDS настроен."
