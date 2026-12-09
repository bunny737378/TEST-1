package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class j8b {
    public static final i8b Companion = new i8b();
    public static final zj7[] t = {e77.H(ip7.t, new gq9(16)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final m8b a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final String g;
    public final String h;
    public final Integer i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;

    public /* synthetic */ j8b(int i, m8b m8bVar, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, h8b.a.e());
            throw null;
        }
        this.a = m8bVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        this.c = str2;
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
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str8;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str9;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str10;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str11;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str12;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str13;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str14;
        }
        if ((i & 262144) == 0) {
            this.s = null;
        } else {
            this.s = str15;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j8b)) {
            return false;
        }
        j8b j8bVar = (j8b) obj;
        return this.a == j8bVar.a && e77.i(this.b, j8bVar.b) && e77.i(this.c, j8bVar.c) && e77.i(this.d, j8bVar.d) && e77.i(this.e, j8bVar.e) && e77.i(this.f, j8bVar.f) && e77.i(this.g, j8bVar.g) && e77.i(this.h, j8bVar.h) && e77.i(this.i, j8bVar.i) && e77.i(this.j, j8bVar.j) && e77.i(this.k, j8bVar.k) && e77.i(this.l, j8bVar.l) && e77.i(this.m, j8bVar.m) && e77.i(this.n, j8bVar.n) && e77.i(this.o, j8bVar.o) && e77.i(this.p, j8bVar.p) && e77.i(this.q, j8bVar.q) && e77.i(this.r, j8bVar.r) && e77.i(this.s, j8bVar.s);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iE = bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.l;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.n;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.o;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.p;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.q;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.r;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.s;
        return iHashCode16 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaywallComponentInteractionData(componentType=");
        sb.append(this.a);
        sb.append(", componentName=");
        sb.append(this.b);
        sb.append(", componentValue=");
        sb.append(this.c);
        sb.append(", componentUrl=");
        sb.append(this.d);
        sb.append(", originIndex=");
        sb.append(this.e);
        sb.append(", destinationIndex=");
        sb.append(this.f);
        sb.append(", originContextName=");
        sb.append(this.g);
        sb.append(", destinationContextName=");
        sb.append(this.h);
        sb.append(", defaultIndex=");
        sb.append(this.i);
        sb.append(", originPackageIdentifier=");
        sb.append(this.j);
        sb.append(", destinationPackageIdentifier=");
        sb.append(this.k);
        sb.append(", defaultPackageIdentifier=");
        sb.append(this.l);
        sb.append(", originProductIdentifier=");
        sb.append(this.m);
        sb.append(", destinationProductIdentifier=");
        sb.append(this.n);
        sb.append(", defaultProductIdentifier=");
        sb.append(this.o);
        sb.append(", currentPackageIdentifier=");
        sb.append(this.p);
        sb.append(", resultingPackageIdentifier=");
        sb.append(this.q);
        sb.append(", currentProductIdentifier=");
        sb.append(this.r);
        sb.append(", resultingProductIdentifier=");
        return tb2.p(sb, this.s, ')');
    }
}
