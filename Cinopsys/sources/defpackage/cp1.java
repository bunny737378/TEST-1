package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class cp1 extends OutputStream {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vp1 t;

    public /* synthetic */ cp1(vp1 vp1Var, byte b) {
        this.q = b;
        this.t = vp1Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.q) {
            case 0:
                break;
            default:
                ((pyc) this.t).close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        switch (this.q) {
            case 0:
                break;
            default:
                pyc pycVar = (pyc) this.t;
                if (!pycVar.u) {
                    pycVar.flush();
                }
                break;
        }
    }

    public final String toString() {
        byte b = this.q;
        vp1 vp1Var = this.t;
        switch (b) {
            case 0:
                return ((dp1) vp1Var) + ".outputStream()";
            default:
                return ((pyc) vp1Var) + ".outputStream()";
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.q;
        vp1 vp1Var = this.t;
        bArr.getClass();
        switch (b) {
            case 0:
                ((dp1) vp1Var).write(bArr, i, i2);
                break;
            default:
                pyc pycVar = (pyc) vp1Var;
                if (!pycVar.u) {
                    pycVar.t.write(bArr, i, i2);
                    pycVar.c();
                } else {
                    w46.k("closed");
                }
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte b = this.q;
        vp1 vp1Var = this.t;
        switch (b) {
            case 0:
                ((dp1) vp1Var).j0(i);
                break;
            default:
                pyc pycVar = (pyc) vp1Var;
                if (!pycVar.u) {
                    pycVar.t.j0((byte) i);
                    pycVar.c();
                } else {
                    w46.k("closed");
                }
                break;
        }
    }

    private final void c() {
    }

    private final void g() {
    }
}
