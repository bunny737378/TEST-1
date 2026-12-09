package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n79 {
    public static final m79 Companion = new m79();
    public static final zj7[] c = {e77.H(ip7.t, new d79(1)), null};
    public final List a;
    public final dy8 b;

    public /* synthetic */ n79(int i, List list, dy8 dy8Var) {
        this.a = (i & 1) == 0 ? mp4.q : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = dy8Var;
        }
    }

    public final List a() {
        return this.a;
    }

    public final dy8 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n79)) {
            return false;
        }
        n79 n79Var = (n79) obj;
        return e77.i(this.a, n79Var.a) && e77.i(this.b, n79Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dy8 dy8Var = this.b;
        return iHashCode + (dy8Var == null ? 0 : dy8Var.hashCode());
    }

    public final String toString() {
        return "MdblistUserHistoryPage(items=" + this.a + ", pagination=" + this.b + ")";
    }
}
