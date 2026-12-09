package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zcf {
    public static final ycf Companion = new ycf();
    public static final zj7[] c = {null, e77.H(ip7.t, new b4f(19))};
    public final int a;
    public final List b;

    public /* synthetic */ zcf(int i, int i2, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, xcf.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final List a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zcf)) {
            return false;
        }
        zcf zcfVar = (zcf) obj;
        return this.a == zcfVar.a && e77.i(this.b, zcfVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        List list = this.b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "SimklListSeason(number=" + this.a + ", episodes=" + this.b + ")";
    }
}
