package io.netty.util.internal.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.NOPLoggerFactory;
import org.slf4j.spi.LocationAwareLogger;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/logging/Slf4JLoggerFactory.class */
public class Slf4JLoggerFactory extends InternalLoggerFactory {
    public static final /* synthetic */ boolean $assertionsDisabled = !Slf4JLoggerFactory.class.desiredAssertionStatus();
    public static final InternalLoggerFactory INSTANCE = new Slf4JLoggerFactory();

    @Deprecated
    public Slf4JLoggerFactory() {
    }

    public Slf4JLoggerFactory(boolean z) {
        if (!$assertionsDisabled && !z) {
            throw new AssertionError();
        }
        if (LoggerFactory.getILoggerFactory() instanceof NOPLoggerFactory) {
            throw new NoClassDefFoundError("NOPLoggerFactory not supported");
        }
    }

    public static InternalLogger wrapLogger(Logger logger) {
        AbstractInternalLogger abstractInternalLogger;
        if (logger instanceof LocationAwareLogger) {
            abstractInternalLogger = locationAwareSlf4JLogger;
            AbstractInternalLogger locationAwareSlf4JLogger = new LocationAwareSlf4JLogger((LocationAwareLogger) logger);
        } else {
            abstractInternalLogger = slf4JLogger;
            AbstractInternalLogger slf4JLogger = new Slf4JLogger(logger);
        }
        return abstractInternalLogger;
    }

    @Override // io.netty.util.internal.logging.InternalLoggerFactory
    public InternalLogger newInstance(String str) {
        return wrapLogger(LoggerFactory.getLogger(str));
    }
}
