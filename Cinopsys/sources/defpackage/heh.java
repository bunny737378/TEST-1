package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class heh {
    public static final geh Companion = new geh();
    public static final zj7[] i = {null, null, e77.H(ip7.t, new bdh(1)), null, null, null, null, null};
    public final int a;
    public final String b;
    public final List c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final Double h;

    public /* synthetic */ heh(int i2, int i3, String str, List list, Integer num, Integer num2, String str2, Integer num3, Double d) {
        if (3 != (i2 & 3)) {
            n7b.c0(i2, 3, feh.a.e());
            throw null;
        }
        this.a = i3;
        this.b = str;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = d;
        }
    }

    public final Integer a() {
        return this.g;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final Integer d() {
        return this.d;
    }

    public final Double e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof heh)) {
            return false;
        }
        heh hehVar = (heh) obj;
        return this.a == hehVar.a && e77.i(this.b, hehVar.b) && e77.i(this.c, hehVar.c) && e77.i(this.d, hehVar.d) && e77.i(this.e, hehVar.e) && e77.i(this.f, hehVar.f) && e77.i(this.g, hehVar.g) && e77.i(this.h, hehVar.h);
    }

    public final String f() {
        return this.f;
    }

    public final List g() {
        return this.c;
    }

    public final Integer h() {
        return this.e;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        List list = this.c;
        int iHashCode = (iE + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d = this.h;
        return iHashCode5 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbAggregateCastMember(id=", this.a, ", name=", this.b, ", roles=");
        sbS.append(this.c);
        sbS.append(", order=");
        sbS.append(this.d);
        sbS.append(", totalEpisodeCount=");
        fk2.v(this.e, ", profilePath=", this.f, ", gender=", sbS);
        sbS.append(this.g);
        sbS.append(", popularity=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
