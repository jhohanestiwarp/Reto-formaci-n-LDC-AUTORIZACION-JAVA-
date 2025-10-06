package com.reto.infraestructure.reactiveweb.shared.helpers.ecs;

public class EcsLogEvent {
    public final String logCode, errorCode, internalMessage, path, messageId, xRequestId;
    public final int httpStatus;

    private EcsLogEvent(Builder b) {
        this.logCode = b.logCode;
        this.errorCode = b.errorCode;
        this.internalMessage = b.internalMessage;
        this.path = b.path;
        this.httpStatus = b.httpStatus;
        this.messageId = b.messageId;
        this.xRequestId = b.xRequestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String logCode, errorCode, internalMessage, path, messageId, xRequestId;
        private int httpStatus;

        public Builder logCode(String v) {
            this.logCode = v;
            return this;
        }

        public Builder errorCode(String v) {
            this.errorCode = v;
            return this;
        }

        public Builder internalMessage(String v) {
            this.internalMessage = v;
            return this;
        }

        public Builder path(String v) {
            this.path = v;
            return this;
        }

        public Builder httpStatus(int v) {
            this.httpStatus = v;
            return this;
        }

        public Builder messageId(String v) {
            this.messageId = v;
            return this;
        }

        public Builder xRequestId(String v) {
            this.xRequestId = v;
            return this;
        }

        public EcsLogEvent build() {
            return new EcsLogEvent(this);
        }
    }
}
