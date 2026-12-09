package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class keh {
    public static final jeh Companion = new jeh();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        bdh bdhVar = new bdh((byte) 2);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, bdhVar), e77.H(ip7Var, new bdh((byte) 3))};
    }

    public /* synthetic */ keh(int i, List list, List list2) {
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

    public final List a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof keh)) {
            return false;
        }
        keh kehVar = (keh) obj;
        return e77.i(this.a, kehVar.a) && e77.i(this.b, kehVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbAggregateCreditsResponse(cast=" + this.a + ", crew=" + this.b + ")";
    }
}
