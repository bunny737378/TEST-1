package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class gy3 implements l1g {
    public final InputStream q;
    public final c1g t;
    public final /* synthetic */ gy0 u;

    public gy3(gy0 gy0Var) {
        this.u = gy0Var;
        Socket socket = (Socket) gy0Var.t;
        this.q = socket.getInputStream();
        this.t = new c1g(socket);
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        dp1Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        c1g c1gVar = this.t;
        c1gVar.f();
        q5e q5eVarW = dp1Var.W(1);
        int iMin = (int) Math.min(j, 8192 - q5eVarW.c);
        try {
            c1gVar.h();
            try {
                try {
                    int i = this.q.read(q5eVarW.a, q5eVarW.c, iMin);
                    if (c1gVar.i()) {
                        throw c1gVar.k(null);
                    }
                    if (i != -1) {
                        q5eVarW.c += i;
                        long j2 = i;
                        dp1Var.t += j2;
                        return j2;
                    }
                    if (q5eVarW.b != q5eVarW.c) {
                        return -1L;
                    }
                    dp1Var.q = q5eVarW.a();
                    t5e.a(q5eVarW);
                    return -1L;
                } catch (IOException e) {
                    if (c1gVar.i()) {
                        throw c1gVar.k(e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                c1gVar.i();
                throw th;
            }
        } catch (AssertionError e2) {
            if (khk.b(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        gy0 gy0Var = this.u;
        c1g c1gVar = this.t;
        c1gVar.h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) gy0Var.u;
                Socket socket = (Socket) gy0Var.t;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 2) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 2;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i != 0) {
                    if (i == 3) {
                        socket.close();
                    } else if (!socket.isClosed() && !socket.isInputShutdown()) {
                        try {
                            socket.shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.q.close();
                        }
                    }
                    if (c1gVar.i()) {
                        throw c1gVar.k(null);
                    }
                    return;
                }
                c1gVar.i();
            } catch (IOException e) {
                if (!c1gVar.i()) {
                    throw e;
                }
                throw c1gVar.k(e);
            }
        } catch (Throwable th) {
            c1gVar.i();
            throw th;
        }
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.t;
    }

    public final String toString() {
        return "source(" + ((Socket) this.u.t) + ')';
    }
}
