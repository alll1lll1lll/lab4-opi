#!/bin/bash
# Деплой через CLI (без файлового сканера)

WAR="$(pwd)/target/web3.war"
JBOSS_HOME="$(cd "$(dirname "$0")/wildfly-26.1.0.Final" && pwd)"
CLI="$JBOSS_HOME/bin/jboss-cli.sh"

export JAVA_HOME="/home/bigfloppa/.sdkman/candidates/java/17.0.19-tem"
export PATH="$JAVA_HOME/bin:$PATH"

if [ ! -f "$WAR" ]; then
  echo "[ERR] $WAR не найден. Сначала запусти: ./build.sh"
  exit 1
fi

echo "==> Деплой $WAR через CLI..."

"$CLI" -c --command="deploy --force $WAR"

if [ $? -eq 0 ]; then
  echo "[OK] Деплой успешен!"
  echo "     Приложение: http://localhost:8080/web3/index.xhtml"
else
  echo "[ERR] Деплой упал. Смотри логи WildFly."
  exit 1
fi
