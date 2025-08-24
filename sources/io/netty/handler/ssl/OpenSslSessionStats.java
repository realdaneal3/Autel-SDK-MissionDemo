package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLContext;
import java.util.concurrent.locks.Lock;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/ssl/OpenSslSessionStats.class */
public final class OpenSslSessionStats {
    private final ReferenceCountedOpenSslContext context;

    public OpenSslSessionStats(ReferenceCountedOpenSslContext referenceCountedOpenSslContext) {
        this.context = referenceCountedOpenSslContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long number() {
        ?? SessionNumber = this;
        Lock lock = SessionNumber.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionNumber = SSLContext.sessionNumber(SessionNumber.context.ctx);
            lock.unlock();
            return SessionNumber;
        } catch (Throwable th) {
            th.unlock();
            throw SessionNumber;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long connect() {
        ?? SessionConnect = this;
        Lock lock = SessionConnect.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionConnect = SSLContext.sessionConnect(SessionConnect.context.ctx);
            lock.unlock();
            return SessionConnect;
        } catch (Throwable th) {
            th.unlock();
            throw SessionConnect;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long connectGood() {
        ?? SessionConnectGood = this;
        Lock lock = SessionConnectGood.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionConnectGood = SSLContext.sessionConnectGood(SessionConnectGood.context.ctx);
            lock.unlock();
            return SessionConnectGood;
        } catch (Throwable th) {
            th.unlock();
            throw SessionConnectGood;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long connectRenegotiate() {
        ?? SessionConnectRenegotiate = this;
        Lock lock = SessionConnectRenegotiate.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionConnectRenegotiate = SSLContext.sessionConnectRenegotiate(SessionConnectRenegotiate.context.ctx);
            lock.unlock();
            return SessionConnectRenegotiate;
        } catch (Throwable th) {
            th.unlock();
            throw SessionConnectRenegotiate;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long accept() {
        ?? SessionAccept = this;
        Lock lock = SessionAccept.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionAccept = SSLContext.sessionAccept(SessionAccept.context.ctx);
            lock.unlock();
            return SessionAccept;
        } catch (Throwable th) {
            th.unlock();
            throw SessionAccept;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long acceptGood() {
        ?? SessionAcceptGood = this;
        Lock lock = SessionAcceptGood.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionAcceptGood = SSLContext.sessionAcceptGood(SessionAcceptGood.context.ctx);
            lock.unlock();
            return SessionAcceptGood;
        } catch (Throwable th) {
            th.unlock();
            throw SessionAcceptGood;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long acceptRenegotiate() {
        ?? SessionAcceptRenegotiate = this;
        Lock lock = SessionAcceptRenegotiate.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionAcceptRenegotiate = SSLContext.sessionAcceptRenegotiate(SessionAcceptRenegotiate.context.ctx);
            lock.unlock();
            return SessionAcceptRenegotiate;
        } catch (Throwable th) {
            th.unlock();
            throw SessionAcceptRenegotiate;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long hits() {
        ?? SessionHits = this;
        Lock lock = SessionHits.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionHits = SSLContext.sessionHits(SessionHits.context.ctx);
            lock.unlock();
            return SessionHits;
        } catch (Throwable th) {
            th.unlock();
            throw SessionHits;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long cbHits() {
        ?? SessionCbHits = this;
        Lock lock = SessionCbHits.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionCbHits = SSLContext.sessionCbHits(SessionCbHits.context.ctx);
            lock.unlock();
            return SessionCbHits;
        } catch (Throwable th) {
            th.unlock();
            throw SessionCbHits;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long misses() {
        ?? SessionMisses = this;
        Lock lock = SessionMisses.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionMisses = SSLContext.sessionMisses(SessionMisses.context.ctx);
            lock.unlock();
            return SessionMisses;
        } catch (Throwable th) {
            th.unlock();
            throw SessionMisses;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long timeouts() {
        ?? SessionTimeouts = this;
        Lock lock = SessionTimeouts.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionTimeouts = SSLContext.sessionTimeouts(SessionTimeouts.context.ctx);
            lock.unlock();
            return SessionTimeouts;
        } catch (Throwable th) {
            th.unlock();
            throw SessionTimeouts;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long cacheFull() {
        ?? SessionCacheFull = this;
        Lock lock = SessionCacheFull.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionCacheFull = SSLContext.sessionCacheFull(SessionCacheFull.context.ctx);
            lock.unlock();
            return SessionCacheFull;
        } catch (Throwable th) {
            th.unlock();
            throw SessionCacheFull;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long ticketKeyFail() {
        ?? SessionTicketKeyFail = this;
        Lock lock = SessionTicketKeyFail.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionTicketKeyFail = SSLContext.sessionTicketKeyFail(SessionTicketKeyFail.context.ctx);
            lock.unlock();
            return SessionTicketKeyFail;
        } catch (Throwable th) {
            th.unlock();
            throw SessionTicketKeyFail;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long ticketKeyNew() {
        ?? SessionTicketKeyNew = this;
        Lock lock = SessionTicketKeyNew.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionTicketKeyNew = SSLContext.sessionTicketKeyNew(SessionTicketKeyNew.context.ctx);
            lock.unlock();
            return SessionTicketKeyNew;
        } catch (Throwable th) {
            th.unlock();
            throw SessionTicketKeyNew;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long ticketKeyRenew() {
        ?? SessionTicketKeyRenew = this;
        Lock lock = SessionTicketKeyRenew.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionTicketKeyRenew = SSLContext.sessionTicketKeyRenew(SessionTicketKeyRenew.context.ctx);
            lock.unlock();
            return SessionTicketKeyRenew;
        } catch (Throwable th) {
            th.unlock();
            throw SessionTicketKeyRenew;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.handler.ssl.OpenSslSessionStats] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    public long ticketKeyResume() {
        ?? SessionTicketKeyResume = this;
        Lock lock = SessionTicketKeyResume.context.ctxLock.readLock();
        lock.lock();
        try {
            SessionTicketKeyResume = SSLContext.sessionTicketKeyResume(SessionTicketKeyResume.context.ctx);
            lock.unlock();
            return SessionTicketKeyResume;
        } catch (Throwable th) {
            th.unlock();
            throw SessionTicketKeyResume;
        }
    }
}
