package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i3f {
    public static final h3f Companion = new h3f();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        s1e s1eVar = new s1e((byte) 21);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, s1eVar), e77.H(ip7Var, new s1e((byte) 22))};
    }

    public /* synthetic */ i3f(int i, List list, List list2) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3f)) {
            return false;
        }
        i3f i3fVar = (i3f) obj;
        return e77.i(this.a, i3fVar.a) && e77.i(this.b, i3fVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklAddToListItems(shows=" + this.a + ", movies=" + this.b + ")";
    }
}
