package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class edh {
    public static final ddh Companion = new ddh();
    public static final zj7[] o;
    public final zdh a;
    public final String b;
    public final ea8 c;
    public final q3j d;
    public final Double e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final List j;
    public final String k;
    public final String l;
    public final boolean m;
    public final String n;

    static {
        neg negVar = new neg((byte) 28);
        ip7 ip7Var = ip7.t;
        o = new zj7[]{e77.H(ip7Var, negVar), null, null, e77.H(ip7Var, new neg((byte) 29)), null, null, null, null, null, e77.H(ip7Var, new bdh((byte) 0)), null, null, null, null};
    }

    public /* synthetic */ edh(int i, zdh zdhVar, String str, ea8 ea8Var, q3j q3jVar, Double d, String str2, boolean z, boolean z2, String str3, List list, String str4, String str5, boolean z3, String str6) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, cdh.a.e());
            throw null;
        }
        this.a = zdhVar;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ea8Var;
        }
        if ((i & 8) == 0) {
            this.d = q3j.t;
        } else {
            this.d = q3jVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
        if ((i & 512) == 0) {
            this.j = mp4.q;
        } else {
            this.j = list;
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
            this.m = false;
        } else {
            this.m = z3;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str6;
        }
    }

    public static edh a(edh edhVar, String str, boolean z, boolean z2, List list, String str2, String str3, String str4, int i) {
        zdh zdhVar = edhVar.a;
        String str5 = edhVar.b;
        ea8 ea8Var = edhVar.c;
        q3j q3jVar = edhVar.d;
        Double d = edhVar.e;
        String str6 = (i & 32) != 0 ? edhVar.f : str;
        boolean z3 = (i & 64) != 0 ? edhVar.g : z;
        boolean z4 = (i & 128) != 0 ? edhVar.h : z2;
        String str7 = edhVar.i;
        List list2 = (i & 512) != 0 ? edhVar.j : list;
        String str8 = (i & 1024) != 0 ? edhVar.k : str2;
        String str9 = (i & 2048) != 0 ? edhVar.l : str3;
        boolean z5 = edhVar.m;
        String str10 = (i & 8192) != 0 ? edhVar.n : str4;
        edhVar.getClass();
        zdhVar.getClass();
        str5.getClass();
        q3jVar.getClass();
        list2.getClass();
        return new edh(zdhVar, str5, ea8Var, q3jVar, d, str6, z3, z4, str7, list2, str8, str9, z5, str10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof edh)) {
            return false;
        }
        edh edhVar = (edh) obj;
        return e77.i(this.a, edhVar.a) && e77.i(this.b, edhVar.b) && e77.i(this.c, edhVar.c) && this.d == edhVar.d && e77.i(this.e, edhVar.e) && e77.i(this.f, edhVar.f) && this.g == edhVar.g && this.h == edhVar.h && e77.i(this.i, edhVar.i) && e77.i(this.j, edhVar.j) && e77.i(this.k, edhVar.k) && e77.i(this.l, edhVar.l) && this.m == edhVar.m && e77.i(this.n, edhVar.n);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        ea8 ea8Var = this.c;
        int iHashCode = (this.d.hashCode() + ((iE + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31)) * 31;
        Double d = this.e;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.f;
        int iD = tb2.d(tb2.d((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.g), 31, this.h);
        String str2 = this.i;
        int iF = bjb.f((iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.j);
        String str3 = this.k;
        int iHashCode3 = (iF + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.l;
        int iD2 = tb2.d((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.m);
        String str5 = this.n;
        return iD2 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TitleCardFacts(subject=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", watchedOn=");
        sb.append(this.c);
        sb.append(", watchedKind=");
        sb.append(this.d);
        sb.append(", rating=");
        sb.append(this.e);
        sb.append(", review=");
        sb.append(this.f);
        sb.append(", spoiler=");
        ee6.t(sb, this.g, ", reviewIsNote=", this.h, ", overview=");
        b3.x(sb, this.i, ", otherRatings=", this.j, ", posterUrl=");
        tb2.A(sb, this.k, ", backdropUrl=", this.l, ", ownBackdrop=");
        sb.append(this.m);
        sb.append(", logoUrl=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public edh(zdh zdhVar, String str, ea8 ea8Var, q3j q3jVar, Double d, String str2, boolean z, boolean z2, String str3, List list, String str4, String str5, boolean z3, String str6) {
        str.getClass();
        this.a = zdhVar;
        this.b = str;
        this.c = ea8Var;
        this.d = q3jVar;
        this.e = d;
        this.f = str2;
        this.g = z;
        this.h = z2;
        this.i = str3;
        this.j = list;
        this.k = str4;
        this.l = str5;
        this.m = z3;
        this.n = str6;
    }

    public /* synthetic */ edh(zdh zdhVar, String str, ea8 ea8Var, q3j q3jVar, Double d, String str2, List list, String str3, String str4, boolean z, int i) {
        this(zdhVar, str, ea8Var, (i & 8) != 0 ? q3j.t : q3jVar, d, null, false, false, str2, (i & 512) != 0 ? mp4.q : list, str3, str4, (i & 4096) != 0 ? false : z, null);
    }
}
