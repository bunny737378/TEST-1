package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f48 {
    public static final e48 Companion = new e48();
    public static final zj7[] f;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    static {
        n08 n08Var = new n08((byte) 1);
        ip7 ip7Var = ip7.t;
        f = new zj7[]{e77.H(ip7Var, n08Var), e77.H(ip7Var, new n08((byte) 2)), e77.H(ip7Var, new n08((byte) 3)), e77.H(ip7Var, new n08((byte) 4)), e77.H(ip7Var, new n08((byte) 5))};
    }

    public /* synthetic */ f48(int i, List list, List list2, List list3, List list4, List list5) {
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
            this.e = list5;
        }
    }

    public final List a() {
        return this.d;
    }

    public final List b() {
        return this.a;
    }

    public final List c() {
        return this.e;
    }

    public final List d() {
        return this.c;
    }

    public final List e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f48)) {
            return false;
        }
        f48 f48Var = (f48) obj;
        return e77.i(this.a, f48Var.a) && e77.i(this.b, f48Var.b) && e77.i(this.c, f48Var.c) && e77.i(this.d, f48Var.d) && e77.i(this.e, f48Var.e);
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
        List list5 = this.e;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("ListItemsNotFound(movies=", ", shows=", ", seasons=", this.a, this.b);
        b3.y(sbK, this.c, ", episodes=", this.d, ", people=");
        return ee6.i(")", sbK, this.e);
    }
}
