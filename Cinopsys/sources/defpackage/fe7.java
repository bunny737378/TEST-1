package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fe7 {
    public static final ee7 Companion = new ee7();
    public static final zj7[] c = {null, e77.H(ip7.t, new rm5(22))};
    public final String a;
    public final List b;

    public /* synthetic */ fe7(int i, String str, List list) {
        this.a = (i & 1) == 0 ? null : str;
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
        if (!(obj instanceof fe7)) {
            return false;
        }
        fe7 fe7Var = (fe7) obj;
        return e77.i(this.a, fe7Var.a) && e77.i(this.b, fe7Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "KlipyCategories(locale=" + this.a + ", categories=" + this.b + ")";
    }
}
