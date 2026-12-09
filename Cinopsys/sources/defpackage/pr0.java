package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class pr0 {
    public final String a;
    public final byte[] b;
    public final frb c;

    public pr0(String str, byte[] bArr, frb frbVar) {
        this.a = str;
        this.b = bArr;
        this.c = frbVar;
    }

    public static ai2 a() {
        ai2 ai2Var = new ai2((byte) 8, false);
        ai2Var.v = frb.q;
        return ai2Var;
    }

    public final pr0 b(frb frbVar) {
        ai2 ai2VarA = a();
        ai2VarA.f0(this.a);
        if (frbVar == null) {
            vbd.s("Null priority");
            return null;
        }
        ai2VarA.v = frbVar;
        ai2VarA.u = this.b;
        return ai2VarA.p();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pr0) {
            pr0 pr0Var = (pr0) obj;
            if (this.a.equals(pr0Var.a)) {
                if (Arrays.equals(this.b, pr0Var.b) && this.c.equals(pr0Var.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return tb2.q(sb, strEncodeToString, ")");
    }
}
