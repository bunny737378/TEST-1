package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cz8 {
    public static final bz8 Companion = new bz8();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        cl8 cl8Var = new cl8((byte) 22);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, cl8Var), e77.H(ip7Var, new cl8((byte) 23))};
    }

    public /* synthetic */ cz8(int i, List list, List list2) {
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
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz8)) {
            return false;
        }
        cz8 cz8Var = (cz8) obj;
        return e77.i(this.a, cz8Var.a) && e77.i(this.b, cz8Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistProfileLists(favorites=" + this.a + ", top=" + this.b + ")";
    }
}
