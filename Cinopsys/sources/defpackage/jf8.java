package defpackage;

import java.io.ByteArrayOutputStream;
import java.text.NumberFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class jf8 extends ByteArrayOutputStream {
    public int q;
    public final short t;
    public boolean u;
    public final Level v;
    public final Logger w;

    /* JADX WARN: Multi-variable type inference failed */
    public jf8(Logger logger, int i) {
        Level level = Level.CONFIG;
        logger.getClass();
        this.w = logger;
        level.getClass();
        this.v = level;
        qgl.q(i >= 0);
        this.t = i;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.u) {
            if (this.q != 0) {
                StringBuilder sb = new StringBuilder("Total: ");
                int i = this.q;
                if (i == 1) {
                    sb.append("1 byte");
                } else {
                    sb.append(NumberFormat.getInstance().format(i));
                    sb.append(" bytes");
                }
                int i2 = ((ByteArrayOutputStream) this).count;
                if (i2 != 0 && i2 < this.q) {
                    sb.append(" (logging first ");
                    int i3 = ((ByteArrayOutputStream) this).count;
                    if (i3 == 1) {
                        sb.append("1 byte");
                    } else {
                        sb.append(NumberFormat.getInstance().format(i3));
                        sb.append(" bytes");
                    }
                    sb.append(")");
                }
                this.w.config(sb.toString());
                if (((ByteArrayOutputStream) this).count != 0) {
                    this.w.log(this.v, toString("UTF-8").replaceAll("[\\x00-\\x09\\x0B\\x0C\\x0E-\\x1F\\x7F]", " "));
                }
            }
            this.u = true;
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        qgl.q(!this.u);
        this.q += i2;
        int i3 = ((ByteArrayOutputStream) this).count;
        short s = this.t;
        if (i3 < s) {
            int i4 = i3 + i2;
            if (i4 > s) {
                i2 += s - i4;
            }
            super.write(bArr, i, i2);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i) {
        qgl.q(!this.u);
        this.q++;
        if (((ByteArrayOutputStream) this).count < this.t) {
            super.write(i);
        }
    }
}
