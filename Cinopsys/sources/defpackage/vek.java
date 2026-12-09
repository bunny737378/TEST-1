package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vek extends bfk {
    public static final rek Companion = new rek();
    public static final zj7[] c = {e77.H(ip7.t, new o2k((byte) 20)), null};
    public final List a;
    public final String b;

    public vek(int i, String str, List list) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, qek.a.e());
            throw null;
        }
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vek)) {
            return false;
        }
        vek vekVar = (vek) obj;
        return e77.i(this.a, vekVar.a) && e77.i(this.b, vekVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Branch(routes=");
        sb.append(this.a);
        sb.append(", fallbackStepId=");
        return tb2.p(sb, this.b, ')');
    }
}
