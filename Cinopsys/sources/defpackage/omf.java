package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class omf {
    public static final nmf Companion = new nmf();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new b4f(27))};
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final List f;

    public /* synthetic */ omf(int i, int i2, String str, String str2, String str3, Integer num, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, mmf.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = mp4.q;
        } else {
            this.f = list;
        }
    }

    public final List a() {
        return this.f;
    }

    public final Integer b() {
        return this.e;
    }

    public final int c() {
        return this.a;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof omf)) {
            return false;
        }
        omf omfVar = (omf) obj;
        return this.a == omfVar.a && e77.i(this.b, omfVar.b) && e77.i(this.c, omfVar.c) && e77.i(this.d, omfVar.d) && e77.i(this.e, omfVar.e) && e77.i(this.f, omfVar.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        return this.f.hashCode() + ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("SimklSeasonDto(number=", this.a, ", title=", this.b, ", overview=");
        tb2.A(sbS, this.c, ", poster=", this.d, ", episodesCount=");
        sbS.append(this.e);
        sbS.append(", episodes=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
