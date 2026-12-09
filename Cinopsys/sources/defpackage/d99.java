package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d99 {
    public static final c99 Companion = new c99();
    public static final zj7[] d;
    public final List a;
    public final List b;
    public final dy8 c;

    static {
        d79 d79Var = new d79((byte) 8);
        ip7 ip7Var = ip7.t;
        d = new zj7[]{e77.H(ip7Var, d79Var), e77.H(ip7Var, new d79((byte) 9)), null};
    }

    public /* synthetic */ d99(int i, List list, List list2, dy8 dy8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = dy8Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d99)) {
            return false;
        }
        d99 d99Var = (d99) obj;
        return e77.i(this.a, d99Var.a) && e77.i(this.b, d99Var.b) && e77.i(this.c, d99Var.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        dy8 dy8Var = this.c;
        return iHashCode2 + (dy8Var != null ? dy8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("MdblistWatchlistResponse(movies=", ", shows=", ", pagination=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(")");
        return sbK.toString();
    }
}
