package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class fy3 implements ssf {
    public final OutputStream q;
    public final c1g t;
    public final /* synthetic */ gy0 u;

    public fy3(gy0 gy0Var) {
        this.u = gy0Var;
        Socket socket = (Socket) gy0Var.t;
        this.q = socket.getOutputStream();
        this.t = new c1g(socket);
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) throws IOException {
        ayc.n(dp1Var.t, 0L, j);
        while (j > 0) {
            c1g c1gVar = this.t;
            c1gVar.f();
            q5e q5eVar = dp1Var.q;
            q5eVar.getClass();
            int iMin = (int) Math.min(j, q5eVar.c - q5eVar.b);
            c1gVar.h();
            try {
                try {
                    this.q.write(q5eVar.a, q5eVar.b, iMin);
                    if (c1gVar.i()) {
                        throw c1gVar.k(null);
                    }
                    int i = q5eVar.b + iMin;
                    q5eVar.b = i;
                    long j2 = iMin;
                    j -= j2;
                    dp1Var.t -= j2;
                    if (i == q5eVar.c) {
                        dp1Var.q = q5eVar.a();
                        t5e.a(q5eVar);
                    }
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
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.q;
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
                    if ((i2 & 1) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 1;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i != 0) {
                    if (i == 3) {
                        socket.close();
                    } else if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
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

    @Override // defpackage.ssf
    public final kbh d() {
        return this.t;
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() throws IOException {
        c1g c1gVar = this.t;
        c1gVar.h();
        try {
            try {
                this.q.flush();
                if (c1gVar.i()) {
                    throw c1gVar.k(null);
                }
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

    public final String toString() {
        return "sink(" + ((Socket) this.u.t) + ')';
    }
}
