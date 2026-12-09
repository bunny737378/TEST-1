package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class kf8 extends FilterInputStream {
    public final jf8 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf8(FilterInputStream filterInputStream, Logger logger, int i) {
        super(filterInputStream);
        Level level = Level.CONFIG;
        this.q = new jf8(logger, i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 > 0) {
            this.q.write(bArr, i, i3);
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = super.read();
        this.q.write(i);
        return i;
    }
}
