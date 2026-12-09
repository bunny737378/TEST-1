package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qfh {
    public static final pfh Companion = new pfh();
    public static final zj7[] g;
    public final String a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;

    static {
        bdh bdhVar = new bdh((byte) 7);
        ip7 ip7Var = ip7.t;
        g = new zj7[]{null, e77.H(ip7Var, bdhVar), e77.H(ip7Var, new bdh((byte) 8)), e77.H(ip7Var, new bdh((byte) 9)), e77.H(ip7Var, new bdh((byte) 10)), e77.H(ip7Var, new bdh((byte) 11))};
    }

    public /* synthetic */ qfh(int i, String str, List list, List list2, List list3, List list4, List list5) {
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
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list5;
        }
    }

    public final List a() {
        return this.f;
    }

    public final List b() {
        return this.c;
    }

    public final List c() {
        return this.b;
    }

    public final List d() {
        return this.e;
    }

    public final List e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qfh)) {
            return false;
        }
        qfh qfhVar = (qfh) obj;
        return e77.i(this.a, qfhVar.a) && e77.i(this.b, qfhVar.b) && e77.i(this.c, qfhVar.c) && e77.i(this.d, qfhVar.d) && e77.i(this.e, qfhVar.e) && e77.i(this.f, qfhVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.d;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List list4 = this.e;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List list5 = this.f;
        return iHashCode5 + (list5 != null ? list5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbCountryProviders(link=");
        sb.append(this.a);
        sb.append(", flatrate=");
        sb.append(this.b);
        sb.append(", buy=");
        b3.y(sb, this.c, ", rent=", this.d, ", free=");
        sb.append(this.e);
        sb.append(", ads=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
