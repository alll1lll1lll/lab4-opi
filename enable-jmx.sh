#!/bin/bash
# Включает стандартный JMX remote в уже запущенный WildFly через jcmd (без перезапуска)

JAVA_BIN="/home/bigfloppa/.sdkman/candidates/java/17.0.19-tem/bin"
JMX_PORT=1099
WSL_IP=$(hostname -I | awk '{print $1}')

PID=$("$JAVA_BIN/jps" -l 2>/dev/null | grep "jboss-modules" | awk '{print $1}')

if [ -z "$PID" ]; then
  echo "[ERR] WildFly не запущен. Сначала запусти: ./start-wildfly.sh"
  exit 1
fi

echo "==> WildFly PID: $PID"
echo "==> WSL IP: $WSL_IP"
echo "==> Включаю JMX remote на порту $JMX_PORT..."

"$JAVA_BIN/jcmd" "$PID" ManagementAgent.start \
  jmxremote.port=$JMX_PORT \
  jmxremote.rmi.port=$JMX_PORT \
  jmxremote.ssl=false \
  jmxremote.authenticate=false

if [ $? -eq 0 ]; then
  echo ""
  echo "[OK] JMX включён!"
  echo "     Подключайся в VisualVM:"
  echo "     File → Add JMX Connection → $WSL_IP:$JMX_PORT"
  echo "     (без пароля, без SSL)"
else
  echo "[ERR] jcmd не сработал. Проверь что WildFly полностью запустился."
fi
