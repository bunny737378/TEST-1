package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a47 extends InputStream {
    public final InputStream q;
    public final kaa t;
    public final qbh u;
    public long w;
    public long v = -1;
    public long x = -1;

    public a47(InputStream inputStream, kaa kaaVar, qbh qbhVar) {
        this.u = qbhVar;
        this.q = inputStream;
        this.t = kaaVar;
        this.w = ((jaa) kaaVar.v.t).C();
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        try {
            return this.q.available();
        } catch (IOException e) {
            qbh qbhVar = this.u;
            kaa kaaVar = this.t;
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final void c(long j) {
        long j2 = this.v;
        if (j2 == -1) {
            this.v = j;
        } else {
            this.v = j2 + j;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        kaa kaaVar = this.t;
        qbh qbhVar = this.u;
        long jB = qbhVar.b();
        if (this.x == -1) {
            this.x = jB;
        }
        try {
            this.q.close();
            long j = this.v;
            if (j != -1) {
                kaaVar.h(j);
            }
            long j2 = this.w;
            if (j2 != -1) {
                gaa gaaVar = kaaVar.v;
                gaaVar.j();
                ((jaa) gaaVar.t).W(j2);
            }
            kaaVar.i(this.x);
            kaaVar.b();
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.q.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.q.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        qbh qbhVar = this.u;
        kaa kaaVar = this.t;
        try {
            int i = this.q.read();
            long jB = qbhVar.b();
            if (this.w == -1) {
                this.w = jB;
            }
            if (i != -1 || this.x != -1) {
                c(1L);
                kaaVar.h(this.v);
                return i;
            }
            this.x = jB;
            kaaVar.i(jB);
            kaaVar.b();
            return i;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        try {
            this.q.reset();
        } catch (IOException e) {
            qbh qbhVar = this.u;
            kaa kaaVar = this.t;
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        qbh qbhVar = this.u;
        kaa kaaVar = this.t;
        try {
            long jSkip = this.q.skip(j);
            long jB = qbhVar.b();
            if (this.w == -1) {
                this.w = jB;
            }
            if (jSkip == 0 && j != 0 && this.x == -1) {
                this.x = jB;
                kaaVar.i(jB);
                return jSkip;
            }
            c(jSkip);
            kaaVar.h(this.v);
            return jSkip;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        qbh qbhVar = this.u;
        kaa kaaVar = this.t;
        try {
            int i3 = this.q.read(bArr, i, i2);
            long jB = qbhVar.b();
            if (this.w == -1) {
                this.w = jB;
            }
            if (i3 == -1 && this.x == -1) {
                this.x = jB;
                kaaVar.i(jB);
                kaaVar.b();
                return i3;
            }
            c(i3);
            kaaVar.h(this.v);
            return i3;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        qbh qbhVar = this.u;
        kaa kaaVar = this.t;
        try {
            int i = this.q.read(bArr);
            long jB = qbhVar.b();
            if (this.w == -1) {
                this.w = jB;
            }
            if (i == -1 && this.x == -1) {
                this.x = jB;
                kaaVar.i(jB);
                kaaVar.b();
                return i;
            }
            c(i);
            kaaVar.h(this.v);
            return i;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }
}
