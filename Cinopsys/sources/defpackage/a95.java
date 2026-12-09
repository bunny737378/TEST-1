package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a95 {
    public static final z85 Companion = new z85();
    public static final zj7[] c = {null, e77.H(ip7.t, new ee4(18))};
    public final boolean a;
    public final List b;

    public /* synthetic */ a95(int i, List list, boolean z) {
        this.a = (i & 1) == 0 ? true : z;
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
        if (!(obj instanceof a95)) {
            return false;
        }
        a95 a95Var = (a95) obj;
        return this.a == a95Var.a && e77.i(this.b, a95Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FestiveConfig(enabled=" + this.a + ", themes=" + this.b + ")";
    }

    public a95(List list, boolean z) {
        this.a = z;
        this.b = list;
    }

    public /* synthetic */ a95() {
        this(mp4.q, true);
    }
}
