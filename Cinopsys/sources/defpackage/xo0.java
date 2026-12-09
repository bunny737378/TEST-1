package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class xo0 extends xe3 {
    public final String a;
    public final byte[] b;

    public xo0(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xe3) {
            xe3 xe3Var = (xe3) obj;
            xo0 xo0Var = (xo0) xe3Var;
            if (this.a.equals(xo0Var.a)) {
                if (xe3Var instanceof xo0) {
                    xo0Var = (xo0) xe3Var;
                }
                if (Arrays.equals(this.b, xo0Var.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "File{filename=" + this.a + ", contents=" + Arrays.toString(this.b) + "}";
    }
}
