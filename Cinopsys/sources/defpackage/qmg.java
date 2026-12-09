package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qmg {
    public static final pmg Companion = new pmg();
    public static final zj7[] e;
    public final List a;
    public final List b;
    public final List c;
    public final List d;

    static {
        neg negVar = new neg((byte) 7);
        ip7 ip7Var = ip7.t;
        e = new zj7[]{e77.H(ip7Var, negVar), e77.H(ip7Var, new neg((byte) 8)), e77.H(ip7Var, new neg((byte) 9)), e77.H(ip7Var, new neg((byte) 10))};
    }

    public /* synthetic */ qmg(int i, List list, List list2, List list3, List list4) {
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
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list4;
        }
    }

    public final List a() {
        return this.d;
    }

    public final List b() {
        return this.a;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qmg)) {
            return false;
        }
        qmg qmgVar = (qmg) obj;
        return e77.i(this.a, qmgVar.a) && e77.i(this.b, qmgVar.b) && e77.i(this.c, qmgVar.c) && e77.i(this.d, qmgVar.d);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.d;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("SyncNotFound(movies=", ", shows=", ", seasons=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(", episodes=");
        sbK.append(this.d);
        sbK.append(")");
        return sbK.toString();
    }
}
