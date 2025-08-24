package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import java.util.concurrent.locks.Lock;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslServerSessionContext.class */
public final class OpenSslServerSessionContext extends OpenSslSessionContext {
    public OpenSslServerSessionContext(ReferenceCountedOpenSslContext referenceCountedOpenSslContext, OpenSslKeyMaterialProvider openSslKeyMaterialProvider) {
        super(referenceCountedOpenSslContext, openSslKeyMaterialProvider);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable, java.util.concurrent.locks.Lock] */
    @Override // javax.net.ssl.SSLSessionContext
    public void setSessionTimeout(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        ?? WriteLock = this.context.ctxLock.writeLock();
        WriteLock.lock();
        try {
            SSLContext.setSessionCacheTimeout(this.context.ctx, i);
            WriteLock.unlock();
        } catch (Throwable th) {
            th.unlock();
            throw WriteLock;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.net.ssl.SSLSessionContext
    public int getSessionTimeout() {
        Lock lock = this.context.ctxLock.readLock();
        lock.lock();
        try {
            int sessionCacheTimeout = (int) SSLContext.getSessionCacheTimeout(this.context.ctx);
            lock.unlock();
            return sessionCacheTimeout;
        } catch (Throwable th) {
            th.unlock();
            throw this;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable, java.util.concurrent.locks.Lock] */
    @Override // javax.net.ssl.SSLSessionContext
    public void setSessionCacheSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        ?? WriteLock = this.context.ctxLock.writeLock();
        WriteLock.lock();
        try {
            SSLContext.setSessionCacheSize(this.context.ctx, i);
            WriteLock.unlock();
        } catch (Throwable th) {
            th.unlock();
            throw WriteLock;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.net.ssl.SSLSessionContext
    public int getSessionCacheSize() {
        Lock lock = this.context.ctxLock.readLock();
        lock.lock();
        try {
            int sessionCacheSize = (int) SSLContext.getSessionCacheSize(this.context.ctx);
            lock.unlock();
            return sessionCacheSize;
        } catch (Throwable th) {
            th.unlock();
            throw this;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable, java.util.concurrent.locks.Lock] */
    @Override // io.netty.handler.ssl.OpenSslSessionContext
    public void setSessionCacheEnabled(boolean z) {
        long j = z ? SSL.SSL_SESS_CACHE_SERVER : SSL.SSL_SESS_CACHE_OFF;
        ?? WriteLock = this.context.ctxLock.writeLock();
        WriteLock.lock();
        try {
            SSLContext.setSessionCacheMode(this.context.ctx, j);
            WriteLock.unlock();
        } catch (Throwable th) {
            th.unlock();
            throw WriteLock;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.ssl.OpenSslSessionContext
    public boolean isSessionCacheEnabled() {
        Lock lock = this.context.ctxLock.readLock();
        lock.lock();
        try {
            boolean z = SSLContext.getSessionCacheMode(this.context.ctx) == SSL.SSL_SESS_CACHE_SERVER;
            lock.unlock();
            return z;
        } catch (Throwable th) {
            th.unlock();
            throw this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionContext] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    public boolean setSessionIdContext(byte[] bArr) {
        ?? sessionIdContext = this;
        Lock lockWriteLock = sessionIdContext.context.ctxLock.writeLock();
        lockWriteLock.lock();
        try {
            sessionIdContext = SSLContext.setSessionIdContext(sessionIdContext.context.ctx, bArr);
            lockWriteLock.unlock();
            return sessionIdContext;
        } catch (Throwable th) {
            th.unlock();
            throw sessionIdContext;
        }
    }
}
