package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class xp4 {
    public final bq4 a;
    public final byte[] b;

    public xp4(bq4 bq4Var, byte[] bArr) {
        if (bq4Var == null) {
            vbd.s("encoding is null");
            throw null;
        }
        if (bArr == null) {
            vbd.s("bytes is null");
            throw null;
        }
        this.a = bq4Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp4)) {
            return false;
        }
        xp4 xp4Var = (xp4) obj;
        if (this.a.equals(xp4Var.a)) {
            return Arrays.equals(this.b, xp4Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
