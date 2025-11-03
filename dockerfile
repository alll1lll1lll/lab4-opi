FROM quay.io/wildfly/wildfly

COPY modules/ /opt/jboss/wildfly/modules/

COPY ${WAR_PATH} /opt/jboss/wildfly/standalone/deployments/

CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0", "-bmanagement", "0.0.0.0"]