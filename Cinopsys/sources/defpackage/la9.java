package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class la9 {
    public static final ka9 Companion = new ka9();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        d79 d79Var = new d79((byte) 14);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, d79Var), e77.H(ip7Var, new d79((byte) 15))};
    }

    public /* synthetic */ la9(int i, List list, List list2) {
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

    public final boolean a() {
        List list = this.a;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        List list2 = this.b;
        return list2 == null || list2.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la9)) {
            return false;
        }
        la9 la9Var = (la9) obj;
        return e77.i(this.a, la9Var.a) && e77.i(this.b, la9Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistWriteRequest(movies=" + this.a + ", shows=" + this.b + ")";
    }

    public la9(List list, List list2) {
        this.a = list;
        this.b = list2;
    }
}
