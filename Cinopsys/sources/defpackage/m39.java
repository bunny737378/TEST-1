package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m39 {
    public static final l39 Companion = new l39();
    public static final zj7[] f;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final dy8 e;

    static {
        cl8 cl8Var = new cl8((byte) 24);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{e77.H(ip7Var, cl8Var), e77.H(ip7Var, new cl8((byte) 25)), e77.H(ip7Var, new cl8((byte) 26)), e77.H(ip7Var, new cl8((byte) 27)), null};
    }

    public /* synthetic */ m39(int i, List list, List list2, List list3, List list4, dy8 dy8Var) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m39)) {
            return false;
        }
        m39 m39Var = (m39) obj;
        return e77.i(this.a, m39Var.a) && e77.i(this.b, m39Var.b) && e77.i(this.c, m39Var.c) && e77.i(this.d, m39Var.d) && e77.i(this.e, m39Var.e);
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
        StringBuilder sbK = ee6.k("MdblistRatingsResponse(movies=", ", shows=", ", seasons=", this.a, this.b);
        b3.y(sbK, this.c, ", episodes=", this.d, ", pagination=");
        sbK.append(this.e);
        sbK.append(")");
        return sbK.toString();
    }
}
