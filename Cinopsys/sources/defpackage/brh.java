package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class brh {
    public static final brh b = new brh((byte) 0);
    public final byte a;

    public brh(byte b2) {
        this.a = b2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof brh) && this.a == ((brh) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new byte[]{this.a});
    }

    public final String toString() {
        return lra.r(new StringBuilder("TraceOptions{sampled="), (this.a & 1) != 0, "}");
    }
}
