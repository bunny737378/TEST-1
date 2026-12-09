package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class juj {
    public static final iuj Companion = new iuj();
    public static final zj7[] c = {null, e77.H(ip7.t, new avi(25))};
    public final String a;
    public final List b;

    public /* synthetic */ juj(int i, String str, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof juj)) {
            return false;
        }
        juj jujVar = (juj) obj;
        return e77.i(this.a, jujVar.a) && e77.i(this.b, jujVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrPlanUsage(plan=" + this.a + ", features=" + this.b + ")";
    }
}
