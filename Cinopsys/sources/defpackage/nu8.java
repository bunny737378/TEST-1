package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nu8 {
    public static final mu8 Companion = new mu8();
    public static final zj7[] p = {null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new cl8(15)), null, null};
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final Boolean g;
    public final Boolean h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final List m;
    public final String n;
    public final String o;

    public /* synthetic */ nu8(int i, Long l, String str, String str2, String str3, Integer num, Integer num2, Boolean bool, Boolean bool2, String str4, String str5, String str6, String str7, List list, String str8, String str9) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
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
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = bool2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str4;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str5;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str6;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str7;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = list;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str9;
        }
    }

    public static nu8 a(nu8 nu8Var, List list) {
        Long l = nu8Var.a;
        String str = nu8Var.b;
        String str2 = nu8Var.c;
        String str3 = nu8Var.d;
        Integer num = nu8Var.e;
        Integer num2 = nu8Var.f;
        Boolean bool = nu8Var.g;
        Boolean bool2 = nu8Var.h;
        String str4 = nu8Var.i;
        String str5 = nu8Var.j;
        String str6 = nu8Var.k;
        String str7 = nu8Var.l;
        String str8 = nu8Var.n;
        String str9 = nu8Var.o;
        nu8Var.getClass();
        return new nu8(l, str, str2, str3, num, num2, bool, bool2, str4, str5, str6, str7, list, str8, str9);
    }

    public final String b() {
        return this.d;
    }

    public final Long c() {
        return this.a;
    }

    public final Integer d() {
        return this.e;
    }

    public final String e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu8)) {
            return false;
        }
        nu8 nu8Var = (nu8) obj;
        return e77.i(this.a, nu8Var.a) && e77.i(this.b, nu8Var.b) && e77.i(this.c, nu8Var.c) && e77.i(this.d, nu8Var.d) && e77.i(this.e, nu8Var.e) && e77.i(this.f, nu8Var.f) && e77.i(this.g, nu8Var.g) && e77.i(this.h, nu8Var.h) && e77.i(this.i, nu8Var.i) && e77.i(this.j, nu8Var.j) && e77.i(this.k, nu8Var.k) && e77.i(this.l, nu8Var.l) && e77.i(this.m, nu8Var.m) && e77.i(this.n, nu8Var.n) && e77.i(this.o, nu8Var.o);
    }

    public final Integer f() {
        return this.f;
    }

    public final String g() {
        return this.b;
    }

    public final List h() {
        return this.m;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.h;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List list = this.m;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.o;
        return iHashCode14 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String i() {
        return this.c;
    }

    public final String j() {
        return this.j;
    }

    public final String k() {
        return this.k;
    }

    public final String l() {
        String str;
        if (n()) {
            return null;
        }
        String str2 = this.j;
        if (str2 != null && edg.E0(str2, "http", false)) {
            return str2;
        }
        String str3 = this.k;
        if (str3 == null || xcg.X0(str3) || (str = this.c) == null || xcg.X0(str)) {
            return null;
        }
        return bjb.q(xw0.a(wv0.w).g, "/lists/", str3, "/", str);
    }

    public final boolean m() {
        Boolean bool = this.g;
        return bool != null ? bool.booleanValue() : e77.i(this.i, "dynamic");
    }

    public final boolean n() {
        return e77.i(this.o, "official");
    }

    public final Boolean o() {
        return this.h;
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("MdblistList(id=", this.a, ", name=", this.b, ", slug=");
        tb2.A(sbN, this.c, ", description=", this.d, ", items=");
        fk2.y(sbN, this.e, ", likes=", this.f, ", dynamic=");
        sbN.append(this.g);
        sbN.append(", isPrivate=");
        sbN.append(this.h);
        sbN.append(", type=");
        tb2.A(sbN, this.i, ", url=", this.j, ", userName=");
        tb2.A(sbN, this.k, ", userAvatarUrl=", this.l, ", poster=");
        sbN.append(this.m);
        sbN.append(", lastUpdatedAt=");
        sbN.append(this.n);
        sbN.append(", source=");
        return tb2.q(sbN, this.o, ")");
    }

    public nu8(Long l, String str, String str2, String str3, Integer num, Integer num2, Boolean bool, Boolean bool2, String str4, String str5, String str6, String str7, List list, String str8, String str9) {
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = num2;
        this.g = bool;
        this.h = bool2;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = list;
        this.n = str8;
        this.o = str9;
    }
}
