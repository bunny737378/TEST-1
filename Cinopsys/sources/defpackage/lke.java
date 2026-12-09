package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lke implements vke {
    public final String A;
    public final jke B;
    public final long C;
    public final boolean D;
    public final boolean E;
    public final bz1 a;
    public final nz1 b;
    public final String c;
    public final boolean d;
    public final String e;
    public final tub f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final mx6 p;
    public final String q;
    public final mx6 r;
    public final mx6 s;
    public final String t;
    public final String u;
    public final hke v;
    public final ike w;
    public final oke x;
    public final tke y;
    public final mx6 z;

    public lke(bz1 bz1Var, nz1 nz1Var, String str, boolean z, String str2, tub tubVar, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, mx6 mx6Var, String str12, mx6 mx6Var2, mx6 mx6Var3, String str13, String str14, hke hkeVar, ike ikeVar, oke okeVar, tke tkeVar, mx6 mx6Var4, String str15, jke jkeVar, long j, boolean z2, boolean z3) {
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        this.a = bz1Var;
        this.b = nz1Var;
        this.c = str;
        this.d = z;
        this.e = str2;
        this.f = tubVar;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.l = str8;
        this.m = str9;
        this.n = str10;
        this.o = str11;
        this.p = mx6Var;
        this.q = str12;
        this.r = mx6Var2;
        this.s = mx6Var3;
        this.t = str13;
        this.u = str14;
        this.v = hkeVar;
        this.w = ikeVar;
        this.x = okeVar;
        this.y = tkeVar;
        this.z = mx6Var4;
        this.A = str15;
        this.B = jkeVar;
        this.C = j;
        this.D = z2;
        this.E = z3;
    }

    @Override // defpackage.vke
    public final String a() {
        String str = this.g;
        String strN = null;
        if (str.length() == 0) {
            str = null;
        }
        String str2 = this.k;
        if (str2.length() == 0) {
            str2 = null;
        }
        String str3 = this.m;
        if (str3 != null) {
            String str4 = this.n;
            if (str4 == null) {
                str4 = "";
            }
            strN = cg5.n(this.l, " ", str3, str4);
        }
        return ql2.R0(ze0.M0(new String[]{str, str2, strN, this.o}), ", ", null, null, null, 62);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    @Override // defpackage.vke
    public final List e() {
        ?? P;
        String str;
        String str2 = this.i;
        String str3 = this.j;
        ArrayList arrayListF1 = ql2.f1(ze0.M0(new String[]{str3, str2}), g());
        tub tubVar = this.f;
        tub tubVar2 = tub.t;
        mx6 mx6Var = this.z;
        if (tubVar == tubVar2) {
            P = new ArrayList();
            Iterator it = mx6Var.iterator();
            while (it.hasNext()) {
                String str4 = ((ske) it.next()).b;
                if (str4 != null) {
                    P.add(str4);
                }
            }
        } else {
            ske skeVar = (ske) ql2.M0(mx6Var);
            String str5 = null;
            if (skeVar != null && (str = skeVar.b) != null && str3 == null) {
                str5 = str;
            }
            P = bn1.P(str5);
        }
        return ql2.f1(arrayListF1, P);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lke)) {
            return false;
        }
        lke lkeVar = (lke) obj;
        return this.a == lkeVar.a && this.b == lkeVar.b && this.c.equals(lkeVar.c) && this.d == lkeVar.d && this.e.equals(lkeVar.e) && this.f == lkeVar.f && this.g.equals(lkeVar.g) && e77.i(this.h, lkeVar.h) && e77.i(this.i, lkeVar.i) && e77.i(this.j, lkeVar.j) && this.k.equals(lkeVar.k) && this.l.equals(lkeVar.l) && e77.i(this.m, lkeVar.m) && e77.i(this.n, lkeVar.n) && e77.i(this.o, lkeVar.o) && e77.i(this.p, lkeVar.p) && this.q.equals(lkeVar.q) && e77.i(this.r, lkeVar.r) && e77.i(this.s, lkeVar.s) && e77.i(this.t, lkeVar.t) && e77.i(this.u, lkeVar.u) && e77.i(this.v, lkeVar.v) && e77.i(this.w, lkeVar.w) && this.x.equals(lkeVar.x) && e77.i(this.y, lkeVar.y) && e77.i(this.z, lkeVar.z) && e77.i(this.A, lkeVar.A) && e77.i(this.B, lkeVar.B) && this.C == lkeVar.C && this.D == lkeVar.D && this.E == lkeVar.E;
    }

    @Override // defpackage.vke
    public final nz1 f() {
        return this.b;
    }

    public final List g() {
        mx6 mx6Var;
        int iOrdinal = this.f.ordinal();
        if (iOrdinal == 3) {
            jke jkeVar = this.B;
            mx6Var = jkeVar != null ? jkeVar.g : null;
            if (mx6Var != null) {
                return mx6Var;
            }
        } else if (iOrdinal == 4) {
            ike ikeVar = this.w;
            mx6Var = ikeVar != null ? ikeVar.c : null;
            if (mx6Var != null) {
                return mx6Var;
            }
        } else if (iOrdinal == 6) {
            tke tkeVar = this.y;
            mx6Var = tkeVar != null ? tkeVar.h : null;
            if (mx6Var != null) {
                return mx6Var;
            }
        }
        return mp4.q;
    }

    @Override // defpackage.vke
    public final bz1 getFormat() {
        return this.a;
    }

    public final int hashCode() {
        int iE = bjb.e((this.f.hashCode() + bjb.e(tb2.d(bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g);
        String str = this.h;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iE2 = bjb.e(bjb.e((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.k), 31, this.l);
        String str4 = this.m;
        int iHashCode3 = (iE2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iD = fk2.d(this.s, fk2.d(this.r, bjb.e(fk2.d(this.p, (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31, this.q), 31), 31);
        String str7 = this.t;
        int iHashCode5 = (iD + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.u;
        int iHashCode6 = (iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31;
        hke hkeVar = this.v;
        int iHashCode7 = (iHashCode6 + (hkeVar == null ? 0 : hkeVar.hashCode())) * 31;
        ike ikeVar = this.w;
        int iHashCode8 = (this.x.hashCode() + ((iHashCode7 + (ikeVar == null ? 0 : ikeVar.hashCode())) * 31)) * 31;
        tke tkeVar = this.y;
        int iD2 = fk2.d(this.z, (iHashCode8 + (tkeVar == null ? 0 : tkeVar.hashCode())) * 31, 31);
        String str9 = this.A;
        int iHashCode9 = (iD2 + (str9 == null ? 0 : str9.hashCode())) * 31;
        jke jkeVar = this.B;
        return Boolean.hashCode(this.E) + tb2.d(bjb.d((iHashCode9 + (jkeVar != null ? jkeVar.hashCode() : 0)) * 31, 31, this.C), 31, this.D);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Profile(format=");
        sb.append(this.a);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", localeTag=");
        bvc.x(this.c, ", rtl=", ", appIcon=", sb, this.d);
        sb.append(this.e);
        sb.append(", design=");
        sb.append(this.f);
        sb.append(", name=");
        tb2.A(sb, this.g, ", username=", this.h, ", avatarUrl=");
        tb2.A(sb, this.i, ", backgroundUrl=", this.j, ", header=");
        tb2.A(sb, this.k, ", watchTimeLabel=", this.l, ", watchTime=");
        tb2.A(sb, this.m, ", watchTimeUnit=", this.n, ", watchTimeNote=");
        sb.append(this.o);
        sb.append(", tiles=");
        sb.append(this.p);
        sb.append(", genresLabel=");
        sb.append(this.q);
        sb.append(", genres=");
        sb.append(this.r);
        sb.append(", qrCodes=");
        sb.append(this.s);
        sb.append(", heroSentence=");
        sb.append(this.t);
        sb.append(", genreSentence=");
        sb.append(this.u);
        sb.append(", heatmap=");
        sb.append(this.v);
        sb.append(", lately=");
        sb.append(this.w);
        sb.append(", receipt=");
        sb.append(this.x);
        sb.append(", week=");
        sb.append(this.y);
        sb.append(", topTitles=");
        sb.append(this.z);
        sb.append(", topCaption=");
        sb.append(this.A);
        sb.append(", month=");
        sb.append(this.B);
        sb.append(", accent=");
        sb.append(this.C);
        sb.append(", accentPicked=");
        sb.append(this.D);
        sb.append(", premium=");
        sb.append(this.E);
        sb.append(")");
        return sb.toString();
    }
}
