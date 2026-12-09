package defpackage;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class af8 extends Writer {
    public final StringBuilder t = new StringBuilder(128);
    public final String q = "FragmentManager";

    public final void c() {
        StringBuilder sb = this.t;
        if (sb.length() > 0) {
            Log.d(this.q, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        c();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                c();
            } else {
                this.t.append(c);
            }
        }
    }
}
