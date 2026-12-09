package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class oei {
    public static final nei Companion = new nei();
    public final String a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final rei h;
    public final uei i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final Integer n;
    public final boolean o;
    public final Integer p;
    public final String q;

    public /* synthetic */ oei(int i, String str, boolean z, boolean z2, String str2, boolean z3, boolean z4, boolean z5, rei reiVar, uei ueiVar, String str3, String str4, String str5, String str6, Integer num, boolean z6, Integer num2, String str7) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, mei.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z3;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z4;
        }
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = reiVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = ueiVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str5;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str6;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = num;
        }
        if ((i & 16384) == 0) {
            this.o = false;
        } else {
            this.o = z6;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = num2;
        }
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = str7;
        }
    }

    public final String a() {
        Map map;
        uei ueiVar = this.i;
        if (ueiVar == null || (map = ueiVar.a) == null) {
            return null;
        }
        return (String) map.get("full");
    }

    public final String b() {
        String str = this.d;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return this.a;
    }

    public final String c() {
        String str;
        rei reiVar = this.h;
        return (reiVar == null || (str = reiVar.a) == null) ? this.a : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oei)) {
            return false;
        }
        oei oeiVar = (oei) obj;
        return e77.i(this.a, oeiVar.a) && this.b == oeiVar.b && this.c == oeiVar.c && e77.i(this.d, oeiVar.d) && this.e == oeiVar.e && this.f == oeiVar.f && this.g == oeiVar.g && e77.i(this.h, oeiVar.h) && e77.i(this.i, oeiVar.i) && e77.i(this.j, oeiVar.j) && e77.i(this.k, oeiVar.k) && e77.i(this.l, oeiVar.l) && e77.i(this.m, oeiVar.m) && e77.i(this.n, oeiVar.n) && this.o == oeiVar.o && e77.i(this.p, oeiVar.p) && e77.i(this.q, oeiVar.q);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iD2 = tb2.d(tb2.d(tb2.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
        rei reiVar = this.h;
        int iHashCode = (iD2 + (reiVar == null ? 0 : reiVar.hashCode())) * 31;
        uei ueiVar = this.i;
        int iHashCode2 = (iHashCode + (ueiVar == null ? 0 : ueiVar.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.n;
        int iD3 = tb2.d((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31, 31, this.o);
        Integer num2 = this.p;
        int iHashCode7 = (iD3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.q;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktUser(username=");
        sb.append(this.a);
        sb.append(", isPrivate=");
        sb.append(this.b);
        sb.append(", deleted=");
        bjb.A(", name=", this.d, ", vip=", sb, this.c);
        ee6.t(sb, this.e, ", vipEp=", this.f, ", director=");
        sb.append(this.g);
        sb.append(", ids=");
        sb.append(this.h);
        sb.append(", images=");
        sb.append(this.i);
        sb.append(", joinedAt=");
        sb.append(this.j);
        sb.append(", location=");
        tb2.A(sb, this.k, ", about=", this.l, ", gender=");
        b3.v(this.n, this.m, ", age=", ", vipOg=", sb);
        sb.append(this.o);
        sb.append(", vipYears=");
        sb.append(this.p);
        sb.append(", vipCoverImage=");
        return tb2.q(sb, this.q, ")");
    }

    public oei(String str, boolean z, boolean z2, String str2, boolean z3, boolean z4, boolean z5, rei reiVar, uei ueiVar, String str3, String str4, String str5, String str6, Integer num, boolean z6, Integer num2, String str7) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = str2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = reiVar;
        this.i = ueiVar;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = str6;
        this.n = num;
        this.o = z6;
        this.p = num2;
        this.q = str7;
    }

    public /* synthetic */ oei(String str, String str2, boolean z, rei reiVar, uei ueiVar, int i) {
        this(str, false, false, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z, false, false, reiVar, ueiVar, null, null, null, null, null, false, null, null);
    }
}
