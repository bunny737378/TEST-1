package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xq6 {
    public static final ff8 a = nf7.a("io.ktor.client.plugins.HttpTimeout");

    static {
        d26.o(vq6.z, new sp5((byte) 28), "HttpTimeout");
    }

    public static final p43 a(ty2 ty2Var, Throwable th) {
        Object obj;
        ty2Var.getClass();
        StringBuilder sb = new StringBuilder("Connect timeout has expired [url=");
        sb.append((psi) ty2Var.t);
        sb.append(", connect_timeout=");
        uq6 uq6Var = (uq6) ty2Var.j();
        if (uq6Var == null || (obj = uq6Var.b) == null) {
            obj = "unknown";
        }
        sb.append(obj);
        sb.append(" ms]");
        return new p43(sb.toString(), th);
    }

    public static final SocketTimeoutException b(ty2 ty2Var, Throwable th) {
        Object obj;
        ty2Var.getClass();
        StringBuilder sb = new StringBuilder("Socket timeout has expired [url=");
        sb.append((psi) ty2Var.t);
        sb.append(", socket_timeout=");
        uq6 uq6Var = (uq6) ty2Var.j();
        if (uq6Var == null || (obj = uq6Var.c) == null) {
            obj = "unknown";
        }
        sb.append(obj);
        sb.append("] ms");
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(sb.toString());
        socketTimeoutException.initCause(th);
        return socketTimeoutException;
    }

    public static final long c(long j) {
        if (j == Long.MAX_VALUE) {
            return 0L;
        }
        return j;
    }
}
