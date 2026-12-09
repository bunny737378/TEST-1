package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class hmc extends InputStream {
    public int q;
    public int t;
    public final /* synthetic */ jmc u;

    public hmc(jmc jmcVar, gmc gmcVar) {
        this.u = jmcVar;
        this.q = jmcVar.z(gmcVar.a + 4);
        this.t = gmcVar.b;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            vbd.s("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.t;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.q;
        jmc jmcVar = this.u;
        jmcVar.v(i4, bArr, i, i2);
        this.q = jmcVar.z(this.q + i2);
        this.t -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        jmc jmcVar = this.u;
        RandomAccessFile randomAccessFile = jmcVar.q;
        if (this.t == 0) {
            return -1;
        }
        randomAccessFile.seek(this.q);
        int i = randomAccessFile.read();
        this.q = jmcVar.z(this.q + 1);
        this.t--;
        return i;
    }
}
