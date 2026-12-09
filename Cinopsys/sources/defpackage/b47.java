package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b47 extends OutputStream {
    public final OutputStream q;
    public final qbh t;
    public final kaa u;
    public long v = -1;

    public b47(OutputStream outputStream, kaa kaaVar, qbh qbhVar) {
        this.q = outputStream;
        this.u = kaaVar;
        this.t = qbhVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        long j = this.v;
        kaa kaaVar = this.u;
        if (j != -1) {
            kaaVar.e(j);
        }
        qbh qbhVar = this.t;
        long jB = qbhVar.b();
        gaa gaaVar = kaaVar.v;
        gaaVar.j();
        ((jaa) gaaVar.t).U(jB);
        try {
            this.q.close();
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            this.q.flush();
        } catch (IOException e) {
            qbh qbhVar = this.t;
            kaa kaaVar = this.u;
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        kaa kaaVar = this.u;
        try {
            this.q.write(i);
            long j = this.v + 1;
            this.v = j;
            kaaVar.e(j);
        } catch (IOException e) {
            cg5.y(this.t, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        kaa kaaVar = this.u;
        try {
            this.q.write(bArr);
            long length = this.v + ((long) bArr.length);
            this.v = length;
            kaaVar.e(length);
        } catch (IOException e) {
            cg5.y(this.t, kaaVar, kaaVar);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        kaa kaaVar = this.u;
        try {
            this.q.write(bArr, i, i2);
            long j = this.v + ((long) i2);
            this.v = j;
            kaaVar.e(j);
        } catch (IOException e) {
            cg5.y(this.t, kaaVar, kaaVar);
            throw e;
        }
    }
}
