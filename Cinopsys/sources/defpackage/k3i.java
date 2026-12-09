package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k3i {
    public static final j3i Companion = new j3i();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        psh pshVar = new psh((byte) 17);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, pshVar), e77.H(ip7Var, new psh((byte) 18))};
    }

    public /* synthetic */ k3i(int i, List list, List list2) {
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
        return this.b;
    }

    public final String b() {
        String str;
        List list = this.b;
        if (list == null || (str = (String) ql2.M0(list)) == null) {
            return null;
        }
        return "https://".concat(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3i)) {
            return false;
        }
        k3i k3iVar = (k3i) obj;
        return e77.i(this.a, k3iVar.a) && e77.i(this.b, k3iVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "TraktPersonImages(fanart=" + this.a + ", headshot=" + this.b + ")";
    }
}
