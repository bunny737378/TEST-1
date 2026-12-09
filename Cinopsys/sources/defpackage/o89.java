package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o89 {
    public static final n89 Companion = new n89();
    public static final zj7[] f;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final dy8 e;

    static {
        d79 d79Var = new d79((byte) 3);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{e77.H(ip7Var, d79Var), e77.H(ip7Var, new d79((byte) 4)), e77.H(ip7Var, new d79((byte) 5)), e77.H(ip7Var, new d79((byte) 6)), null};
    }

    public /* synthetic */ o89(int i, List list, List list2, List list3, List list4, dy8 dy8Var) {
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
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = dy8Var;
        }
    }

    public final List a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o89)) {
            return false;
        }
        o89 o89Var = (o89) obj;
        return e77.i(this.a, o89Var.a) && e77.i(this.b, o89Var.b) && e77.i(this.c, o89Var.c) && e77.i(this.d, o89Var.d) && e77.i(this.e, o89Var.e);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        dy8 dy8Var = this.e;
        return iHashCode4 + (dy8Var != null ? dy8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("MdblistWatchedResponse(movies=", ", episodes=", ", shows=", this.a, this.b);
        b3.y(sbK, this.c, ", seasons=", this.d, ", pagination=");
        sbK.append(this.e);
        sbK.append(")");
        return sbK.toString();
    }
}
