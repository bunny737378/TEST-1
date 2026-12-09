package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class za8 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final String k;
    public final String l;
    public final int m;
    public final String n;
    public final String o;
    public final boolean p;
    public final boolean q;
    public final String r;
    public final String s;
    public final boolean t;

    public /* synthetic */ za8(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, String str7, String str8, String str9, int i, String str10, String str11, boolean z3, String str12, String str13, int i2) {
        this(0L, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, str4, str5, str6, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? true : z2, (i2 & 512) != 0 ? "rank" : str7, (i2 & 1024) != 0 ? "asc" : str8, (i2 & 2048) != 0 ? null : str9, i, str10, str11, (32768 & i2) != 0 ? false : z3, false, (131072 & i2) != 0 ? null : str12, (i2 & 262144) != 0 ? null : str13, false);
    }

    public static za8 a(za8 za8Var, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, String str7, int i, String str8, boolean z3, String str9, String str10, int i2) {
        long j = za8Var.a;
        String str11 = za8Var.b;
        String str12 = za8Var.c;
        String str13 = (i2 & 8) != 0 ? za8Var.d : str;
        String str14 = (i2 & 16) != 0 ? za8Var.e : str2;
        String str15 = (i2 & 32) != 0 ? za8Var.f : str3;
        String str16 = (i2 & 64) != 0 ? za8Var.g : str4;
        boolean z4 = (i2 & 128) != 0 ? za8Var.h : z;
        boolean z5 = (i2 & 256) != 0 ? za8Var.i : z2;
        String str17 = (i2 & 512) != 0 ? za8Var.j : str5;
        String str18 = (i2 & 1024) != 0 ? za8Var.k : str6;
        String str19 = (i2 & 2048) != 0 ? za8Var.l : str7;
        int i3 = (i2 & 4096) != 0 ? za8Var.m : i;
        String str20 = str13;
        String str21 = za8Var.n;
        String str22 = (i2 & 16384) != 0 ? za8Var.o : str8;
        boolean z6 = (i2 & 32768) != 0 ? za8Var.p : z3;
        boolean z7 = za8Var.q;
        String str23 = (i2 & 131072) != 0 ? za8Var.r : str9;
        String str24 = (i2 & 262144) != 0 ? za8Var.s : str10;
        boolean z8 = za8Var.t;
        za8Var.getClass();
        str11.getClass();
        str14.getClass();
        str16.getClass();
        str17.getClass();
        str18.getClass();
        str21.getClass();
        str22.getClass();
        return new za8(j, str11, str12, str20, str14, str15, str16, z4, z5, str17, str18, str19, i3, str21, str22, z6, z7, str23, str24, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za8)) {
            return false;
        }
        za8 za8Var = (za8) obj;
        return this.a == za8Var.a && e77.i(this.b, za8Var.b) && e77.i(this.c, za8Var.c) && e77.i(this.d, za8Var.d) && e77.i(this.e, za8Var.e) && e77.i(this.f, za8Var.f) && e77.i(this.g, za8Var.g) && this.h == za8Var.h && this.i == za8Var.i && e77.i(this.j, za8Var.j) && e77.i(this.k, za8Var.k) && e77.i(this.l, za8Var.l) && this.m == za8Var.m && e77.i(this.n, za8Var.n) && e77.i(this.o, za8Var.o) && this.p == za8Var.p && this.q == za8Var.q && e77.i(this.r, za8Var.r) && e77.i(this.s, za8Var.s) && this.t == za8Var.t;
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iE2 = bjb.e((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iE3 = bjb.e(bjb.e(tb2.d(tb2.d(bjb.e((iE2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
        String str4 = this.l;
        int iD = tb2.d(tb2.d(bjb.e(bjb.e(bjb.b(this.m, (iE3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31, this.n), 31, this.o), 31, this.p), 31, this.q);
        String str5 = this.r;
        int iHashCode2 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        return Boolean.hashCode(this.t) + ((iHashCode2 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "LocalListEntity(id=", ", localId=", this.b);
        tb2.A(sbJ, ", backendId=", this.c, ", slug=", this.d);
        tb2.A(sbJ, ", name=", this.e, ", description=", this.f);
        sbJ.append(", privacy=");
        sbJ.append(this.g);
        sbJ.append(", displayNumbers=");
        sbJ.append(this.h);
        sbJ.append(", allowComments=");
        sbJ.append(this.i);
        sbJ.append(", sortBy=");
        sbJ.append(this.j);
        tb2.A(sbJ, ", sortHow=", this.k, ", shareLink=", this.l);
        sbJ.append(", itemCount=");
        sbJ.append(this.m);
        sbJ.append(", createdAt=");
        sbJ.append(this.n);
        sbJ.append(", updatedAt=");
        sbJ.append(this.o);
        sbJ.append(", isDynamic=");
        sbJ.append(this.p);
        sbJ.append(", hasLocalOrder=");
        sbJ.append(this.q);
        sbJ.append(", listType=");
        sbJ.append(this.r);
        sbJ.append(", mediaType=");
        sbJ.append(this.s);
        sbJ.append(", showProgress=");
        sbJ.append(this.t);
        sbJ.append(")");
        return sbJ.toString();
    }

    public za8(long j, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, String str7, String str8, String str9, int i, String str10, String str11, boolean z3, boolean z4, String str12, String str13, boolean z5) {
        str.getClass();
        str4.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str10.getClass();
        str11.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = z;
        this.i = z2;
        this.j = str7;
        this.k = str8;
        this.l = str9;
        this.m = i;
        this.n = str10;
        this.o = str11;
        this.p = z3;
        this.q = z4;
        this.r = str12;
        this.s = str13;
        this.t = z5;
    }
}
