package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rke implements vke {
    public final boolean A;
    public final boolean B;
    public final bz1 a;
    public final nz1 b;
    public final String c;
    public final boolean d;
    public final String e;
    public final hdh f;
    public final idh g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final String m;
    public final uk1 n;
    public final List o;
    public final Integer p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final qke v;
    public final String w;
    public final String x;
    public final String y;
    public final long z;

    public rke(bz1 bz1Var, nz1 nz1Var, String str, boolean z, String str2, hdh hdhVar, idh idhVar, String str3, String str4, String str5, String str6, boolean z2, String str7, uk1 uk1Var, List list, Integer num, String str8, String str9, String str10, String str11, String str12, qke qkeVar, String str13, String str14, String str15, long j, boolean z3, boolean z4) {
        str3.getClass();
        this.a = bz1Var;
        this.b = nz1Var;
        this.c = str;
        this.d = z;
        this.e = str2;
        this.f = hdhVar;
        this.g = idhVar;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = z2;
        this.m = str7;
        this.n = uk1Var;
        this.o = list;
        this.p = num;
        this.q = str8;
        this.r = str9;
        this.s = str10;
        this.t = str11;
        this.u = str12;
        this.v = qkeVar;
        this.w = str13;
        this.x = str14;
        this.y = str15;
        this.z = j;
        this.A = z3;
        this.B = z4;
    }

    @Override // defpackage.vke
    public final String a() {
        String str = this.h;
        if (str.length() == 0) {
            str = null;
        }
        String str2 = this.i;
        if (str2.length() == 0) {
            str2 = null;
        }
        String str3 = this.k;
        return ql2.R0(ze0.M0(new String[]{str, str2, str3 != null ? str3.concat("/10") : null, this.j}), ", ", null, null, null, 62);
    }

    @Override // defpackage.vke
    public final boolean b() {
        return this.d;
    }

    @Override // defpackage.vke
    public final String c() {
        return this.f.name();
    }

    @Override // defpackage.vke
    public final String d() {
        return this.e;
    }

    @Override // defpackage.vke
    public final List e() {
        return ze0.M0(new String[]{this.r, this.s, this.f == hdh.x ? this.t : null, this.y});
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rke)) {
            return false;
        }
        rke rkeVar = (rke) obj;
        return this.a == rkeVar.a && this.b == rkeVar.b && this.c.equals(rkeVar.c) && this.d == rkeVar.d && this.e.equals(rkeVar.e) && this.f == rkeVar.f && this.g == rkeVar.g && e77.i(this.h, rkeVar.h) && this.i.equals(rkeVar.i) && e77.i(this.j, rkeVar.j) && e77.i(this.k, rkeVar.k) && this.l == rkeVar.l && e77.i(this.m, rkeVar.m) && this.n == rkeVar.n && this.o.equals(rkeVar.o) && e77.i(this.p, rkeVar.p) && e77.i(this.q, rkeVar.q) && e77.i(this.r, rkeVar.r) && e77.i(this.s, rkeVar.s) && e77.i(this.t, rkeVar.t) && e77.i(this.u, rkeVar.u) && this.v.equals(rkeVar.v) && this.w.equals(rkeVar.w) && e77.i(this.x, rkeVar.x) && e77.i(this.y, rkeVar.y) && this.z == rkeVar.z && this.A == rkeVar.A && this.B == rkeVar.B;
    }

    @Override // defpackage.vke
    public final nz1 f() {
        return this.b;
    }

    @Override // defpackage.vke
    public final bz1 getFormat() {
        return this.a;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e((this.g.hashCode() + ((this.f.hashCode() + bjb.e(tb2.d(bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e)) * 31)) * 31, 31, this.h), 31, this.i);
        String str = this.j;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.k;
        int iD = tb2.d((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.l);
        String str3 = this.m;
        int iF = bjb.f((this.n.hashCode() + ((iD + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31, 31, this.o);
        Integer num = this.p;
        int iHashCode2 = (iF + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.q;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.r;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.t;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.u;
        int iE2 = bjb.e((this.v.hashCode() + ((iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31)) * 31, 31, this.w);
        String str9 = this.x;
        int iHashCode7 = (iE2 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.y;
        return Boolean.hashCode(this.B) + tb2.d(bjb.d((iHashCode7 + (str10 != null ? str10.hashCode() : 0)) * 31, 31, this.z), 31, this.A);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Title(format=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", localeTag=");
        bvc.x(this.c, ", rtl=", ", appIcon=", sb, this.d);
        sb.append(this.e);
        sb.append(", design=");
        sb.append(this.f);
        sb.append(", layout=");
        sb.append(this.g);
        sb.append(", title=");
        sb.append(this.h);
        sb.append(", what=");
        tb2.A(sb, this.i, ", watched=", this.j, ", rating=");
        bvc.x(this.k, ", fiveStars=", ", review=", sb, this.l);
        sb.append(this.m);
        sb.append(", bodyKind=");
        sb.append(this.n);
        sb.append(", otherRatings=");
        sb.append(this.o);
        sb.append(", clampLines=");
        sb.append(this.p);
        sb.append(", fullReview=");
        tb2.A(sb, this.q, ", posterUrl=", this.r, ", backdropUrl=");
        tb2.A(sb, this.s, ", logoUrl=", this.t, ", watchedDate=");
        sb.append(this.u);
        sb.append(", ticket=");
        sb.append(this.v);
        sb.append(", name=");
        tb2.A(sb, this.w, ", username=", this.x, ", avatarUrl=");
        sb.append(this.y);
        sb.append(", accent=");
        sb.append(this.z);
        sb.append(", accentPicked=");
        sb.append(this.A);
        sb.append(", premium=");
        sb.append(this.B);
        sb.append(")");
        return sb.toString();
    }
}
