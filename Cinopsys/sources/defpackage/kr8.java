package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kr8 {
    public static final jr8 Companion = new jr8();
    public static final zj7[] c = {e77.H(ip7.t, new cl8(9)), null};
    public final List a;
    public final dy8 b;

    public /* synthetic */ kr8(int i, List list, dy8 dy8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = dy8Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kr8)) {
            return false;
        }
        kr8 kr8Var = (kr8) obj;
        return e77.i(this.a, kr8Var.a) && e77.i(this.b, kr8Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        dy8 dy8Var = this.b;
        return iHashCode + (dy8Var != null ? dy8Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistDroppedResponse(shows=" + this.a + ", pagination=" + this.b + ")";
    }
}
