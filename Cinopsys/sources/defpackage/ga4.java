package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ga4 {
    public final List a;
    public final List b;
    public final rc5 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ga4(List list, List list2, rc5 rc5Var, String str, int i) {
        int i2 = i & 1;
        List list3 = mp4.q;
        this(i2 != 0 ? list3 : list, (i & 2) == 0 ? list2 : list3, (i & 4) != 0 ? new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047) : rc5Var, (i & 8) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ga4)) {
            return false;
        }
        ga4 ga4Var = (ga4) obj;
        return e77.i(this.a, ga4Var.a) && e77.i(this.b, ga4Var.b) && e77.i(this.c, ga4Var.c) && e77.i(this.d, ga4Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + bjb.f(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("DiscoverFilter(genres=", ", networkIds=", ", advancedFilters=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(", window=");
        sbK.append(this.d);
        sbK.append(")");
        return sbK.toString();
    }

    public ga4(List list, List list2, rc5 rc5Var, String str) {
        list.getClass();
        list2.getClass();
        rc5Var.getClass();
        this.a = list;
        this.b = list2;
        this.c = rc5Var;
        this.d = str;
    }
}
