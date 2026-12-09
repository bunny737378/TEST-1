package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a9g {
    public static final z8g Companion = new z8g();
    public static final zj7[] e = {null, null, null, e77.H(ip7.t, new w9e(14))};
    public final boolean a;
    public final String b;
    public final int c;
    public final List d;

    public /* synthetic */ a9g(int i, int i2, String str, List list, boolean z) {
        this.a = (i & 1) == 0 ? false : z;
        this.b = (i & 2) == 0 ? "" : str;
        this.c = (i & 4) == 0 ? 3 : i2;
        if ((i & 8) == 0) {
            this.d = mp4.q;
        } else {
            this.d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9g)) {
            return false;
        }
        a9g a9gVar = (a9g) obj;
        return this.a == a9gVar.a && e77.i(this.b, a9gVar.b) && this.c == a9gVar.c && e77.i(this.d, a9gVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "StatsPaywallConfig(enabled=" + this.a + ", minVersion=" + this.b + ", freeSectionsCount=" + this.c + ", unlockProductIds=" + this.d + ")";
    }

    public a9g(int i, String str, List list, boolean z) {
        str.getClass();
        list.getClass();
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = list;
    }
}
