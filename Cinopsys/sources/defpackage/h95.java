package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h95 {
    public static final g95 Companion = new g95();
    public static final zj7[] c = {null, e77.H(ip7.t, new ee4(19))};
    public final String a;
    public final List b;

    public /* synthetic */ h95(int i, String str, List list) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = mp4.q;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h95)) {
            return false;
        }
        h95 h95Var = (h95) obj;
        return e77.i(this.a, h95Var.a) && e77.i(this.b, h95Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FestiveFlybyConfig(art=" + this.a + ", days=" + this.b + ")";
    }
}
