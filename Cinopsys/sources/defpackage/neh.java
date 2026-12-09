package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class neh {
    public static final meh Companion = new meh();
    public static final zj7[] i = {null, null, e77.H(ip7.t, new bdh(4)), null, null, null, null, null};
    public final int a;
    public final String b;
    public final List c;
    public final String d;
    public final Integer e;
    public final String f;
    public final Integer g;
    public final Double h;

    public /* synthetic */ neh(int i2, int i3, String str, List list, String str2, Integer num, String str3, Integer num2, Double d) {
        if (3 != (i2 & 3)) {
            n7b.c0(i2, 3, leh.a.e());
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
            this.d = str2;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = d;
        }
    }

    public final String a() {
        return this.d;
    }

    public final Integer b() {
        return this.g;
    }

    public final int c() {
        return this.a;
    }

    public final List d() {
        return this.c;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof neh)) {
            return false;
        }
        neh nehVar = (neh) obj;
        return this.a == nehVar.a && e77.i(this.b, nehVar.b) && e77.i(this.c, nehVar.c) && e77.i(this.d, nehVar.d) && e77.i(this.e, nehVar.e) && e77.i(this.f, nehVar.f) && e77.i(this.g, nehVar.g) && e77.i(this.h, nehVar.h);
    }

    public final Double f() {
        return this.h;
    }

    public final String g() {
        return this.f;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        List list = this.c;
        int iHashCode = (iE + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.h;
        return iHashCode5 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbAggregateCrewMember(id=", this.a, ", name=", this.b, ", jobs=");
        sbS.append(this.c);
        sbS.append(", department=");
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
