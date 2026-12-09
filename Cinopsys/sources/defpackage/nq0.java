package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class nq0 {
    public final String a;
    public final ArrayList b;

    public nq0(String str, ArrayList arrayList) {
        if (str == null) {
            vbd.s("Null userAgent");
            throw null;
        }
        this.a = str;
        this.b = arrayList;
    }

    public static nq0 a(String str, ArrayList arrayList) {
        return new nq0(str, arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nq0)) {
            return false;
        }
        nq0 nq0Var = (nq0) obj;
        return this.a.equals(nq0Var.a) && this.b.equals(nq0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.a + ", usedDates=" + this.b + "}";
    }
}
