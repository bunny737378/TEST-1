package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class f9a extends FilterInputStream {
    public long q;
    public final /* synthetic */ pq0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9a(pq0 pq0Var, InputStream inputStream) {
        super(inputStream);
        this.t = pq0Var;
        this.q = 0L;
    }

    public final void c() throws IOException {
        String headerField = ((HttpURLConnection) this.t.u).getHeaderField("Content-Length");
        long j = headerField == null ? -1L : Long.parseLong(headerField);
        if (j != -1) {
            long j2 = this.q;
            if (j2 == 0 || j2 >= j) {
                return;
            }
            throw new IOException("Connection closed prematurely: bytesRead = " + this.q + ", Content-Length = " + j);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i == -1) {
            c();
            return i;
        }
        this.q++;
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j);
        this.q += jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 == -1) {
            c();
            return i3;
        }
        this.q += (long) i3;
        return i3;
    }
}
