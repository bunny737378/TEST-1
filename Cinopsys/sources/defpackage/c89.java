package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c89 {
    public static final b89 Companion = new b89();
    public static final zj7[] c = {e77.H(ip7.t, new d79(2)), null};
    public final List a;
    public final dy8 b;

    public /* synthetic */ c89(int i, List list, dy8 dy8Var) {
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
        if (!(obj instanceof c89)) {
            return false;
        }
        c89 c89Var = (c89) obj;
        return e77.i(this.a, c89Var.a) && e77.i(this.b, c89Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dy8 dy8Var = this.b;
        return iHashCode + (dy8Var == null ? 0 : dy8Var.hashCode());
    }

    public final String toString() {
        return "MdblistUserRatingsPage(items=" + this.a + ", pagination=" + this.b + ")";
    }
}
