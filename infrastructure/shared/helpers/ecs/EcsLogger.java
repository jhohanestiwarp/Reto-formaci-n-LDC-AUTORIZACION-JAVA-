package com.reto.infraestructure.reactiveweb.shared.helpers.ecs;

import org.slf4j.*;

public final class EcsLogger {
    private static final Logger log = LoggerFactory.getLogger("ECS");
    private static final EcsLogger I = new EcsLogger();

    private EcsLogger() {
    }

    public static EcsLogger get() {
        return I;
    }

    public void error(EcsLogEvent e, Throwable t) {
        log.error("{} | status={} | code={} | tech='{}' | path={} | mid={} | xid={}", e.logCode, e.httpStatus, e.errorCode, e.internalMessage, e.path, e.messageId, e.xRequestId, t);
    }
}
