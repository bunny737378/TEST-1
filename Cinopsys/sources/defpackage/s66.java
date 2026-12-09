package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s66 implements u66 {
    public final byte[] a;

    public s66(byte[] bArr) {
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s66) {
            return Arrays.equals(this.a, ((s66) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }
}
