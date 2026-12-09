package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class be6 {
    public static final ae6 Companion = new ae6();
    public static final zj7[] d;
    public final List a;
    public final List b;
    public final List c;

    static {
        rm5 rm5Var = new rm5((byte) 9);
        ip7 ip7Var = ip7.t;
        d = new zj7[]{e77.H(ip7Var, rm5Var), e77.H(ip7Var, new rm5((byte) 10)), e77.H(ip7Var, new rm5((byte) 11))};
    }

    public /* synthetic */ be6(int i, List list, List list2, List list3) {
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
    }

    public final List a() {
        return this.a;
    }

    public final List b() {
        return this.c;
    }

    public final List c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be6)) {
            return false;
        }
        be6 be6Var = (be6) obj;
        return e77.i(this.a, be6Var.a) && e77.i(this.b, be6Var.b) && e77.i(this.c, be6Var.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return ee6.i(")", ee6.k("HiddenNotFound(movies=", ", shows=", ", seasons=", this.a, this.b), this.c);
    }
}
