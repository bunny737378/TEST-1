package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class v7b extends OutputStream {
    public static final v7b t = new v7b();
    public final /* synthetic */ byte q = 0;

    public final String toString() {
        switch (this.q) {
            case 1:
                return "ByteStreams.nullOutputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        switch (this.q) {
            case 0:
                bArr.getClass();
                break;
            default:
                bArr.getClass();
                qgl.A(i, i2 + i, bArr.length);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        switch (this.q) {
            case 1:
                bArr.getClass();
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        byte b = this.q;
    }

    private final void c(int i) {
    }

    private final void g(int i) {
    }
}
