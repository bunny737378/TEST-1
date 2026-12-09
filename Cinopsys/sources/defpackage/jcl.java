package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class jcl extends InputStream {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ Object t;

    public jcl(vh3 vh3Var) {
        this.t = vh3Var;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                vh3 vh3Var = (vh3) obj;
                try {
                    Inflater inflater = (Inflater) vh3Var.t;
                    Inflater inflater2 = (Inflater) vh3Var.t;
                    int iInflate = inflater.inflate(bArr, i, i2);
                    if (iInflate > 0) {
                        return iInflate;
                    }
                    if (i2 == 0) {
                        return 0;
                    }
                    if (inflater2.getRemaining() == 0) {
                        return -1;
                    }
                    int remaining = inflater2.getRemaining();
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 70 + String.valueOf(remaining).length());
                    sb.append("Read no bytes (requested up to ");
                    sb.append(i2);
                    sb.append(") but did not reach end of stream, had ");
                    sb.append(remaining);
                    throw new IOException(sb.toString());
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            default:
                return ((gj2) obj).E(bArr, i, i2);
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        switch (this.q) {
            case 1:
                if (j <= 0) {
                    return 0L;
                }
                int i = j > 2147483647L ? Integer.MAX_VALUE : (int) j;
                ((gj2) this.t).F(i);
                return i;
            default:
                return super.skip(j);
        }
    }

    public jcl(vh3 vh3Var, gj2 gj2Var) {
        this.t = gj2Var;
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.q) {
            case 0:
                byte[] bArr = new byte[1];
                if (read(bArr, 0, 1) != -1) {
                    return bArr[0];
                }
                return -1;
            default:
                byte[] bArr2 = new byte[1];
                if (((gj2) this.t).E(bArr2, 0, 1) != -1) {
                    return bArr2[0];
                }
                return -1;
        }
    }
}
