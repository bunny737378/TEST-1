package defpackage;

import java.io.FilterInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class s63 extends FilterInputStream {
    public boolean q;

    public s63(f9a f9aVar) {
        super(f9aVar);
        this.q = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.q || ((FilterInputStream) this).in == null) {
            return;
        }
        try {
            int i = lt1.a;
            while (read(new byte[8192]) != -1) {
            }
            ((FilterInputStream) this).in.close();
        } finally {
            this.q = true;
        }
    }
}
