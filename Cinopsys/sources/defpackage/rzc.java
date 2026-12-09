package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class rzc {
    public static final qzc Companion = new qzc();
    public static final zj7[] o;
    public final List a;
    public final Long b;
    public final hqb c;
    public final Double d;
    public final String e;
    public final String f;
    public final xbb g;
    public final List h;
    public final l9d i;
    public final List j;
    public final boolean k;
    public final String l;
    public final String m;
    public final String n;

    static {
        noc nocVar = new noc((byte) 8);
        ip7 ip7Var = ip7.t;
        o = new zj7[]{e77.H(ip7Var, nocVar), null, null, null, null, null, null, e77.H(ip7Var, new noc((byte) 9)), null, e77.H(ip7Var, new noc((byte) 10)), null, null, null, null};
    }

    public rzc(int i, List list, Long l, hqb hqbVar, Double d, String str, String str2, xbb xbbVar, List list2, l9d l9dVar, List list3, boolean z, String str3, String str4, String str5) {
        String str6;
        String str7 = null;
        if (1 != (i & 1)) {
            n7b.c0(i, 1, pzc.a.e());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = hqbVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
            xbbVar = null;
        } else {
            this.g = xbbVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = list2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = l9dVar;
        }
        if ((i & 512) == 0) {
            this.j = mp4.q;
        } else {
            this.j = list3;
        }
        if ((i & 1024) == 0) {
            this.k = false;
        } else {
            this.k = z;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str3;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str4;
        }
        if ((i & 8192) != 0) {
            this.n = str5;
            return;
        }
        if (xbbVar != null && (str6 = xbbVar.u) != null && str6.length() != 0) {
            str7 = str6;
        }
        this.n = str7;
    }

    public static rzc a(rzc rzcVar, hqb hqbVar) {
        List list = rzcVar.a;
        Long l = rzcVar.b;
        Double d = rzcVar.d;
        String str = rzcVar.e;
        String str2 = rzcVar.f;
        xbb xbbVar = rzcVar.g;
        List list2 = rzcVar.h;
        l9d l9dVar = rzcVar.i;
        List list3 = rzcVar.j;
        boolean z = rzcVar.k;
        String str3 = rzcVar.l;
        String str4 = rzcVar.m;
        list.getClass();
        list3.getClass();
        return new rzc(list, l, hqbVar, d, str, str2, xbbVar, list2, l9dVar, list3, z, str3, str4);
    }

    public final hqb b() {
        return this.c;
    }

    public final List c() {
        return this.a;
    }

    public final Long d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rzc)) {
            return false;
        }
        rzc rzcVar = (rzc) obj;
        return e77.i(this.a, rzcVar.a) && e77.i(this.b, rzcVar.b) && e77.i(this.c, rzcVar.c) && e77.i(this.d, rzcVar.d) && e77.i(this.e, rzcVar.e) && e77.i(this.f, rzcVar.f) && e77.i(this.g, rzcVar.g) && e77.i(this.h, rzcVar.h) && e77.i(this.i, rzcVar.i) && e77.i(this.j, rzcVar.j) && this.k == rzcVar.k && e77.i(this.l, rzcVar.l) && e77.i(this.m, rzcVar.m);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        hqb hqbVar = this.c;
        int iHashCode3 = (iHashCode2 + (hqbVar == null ? 0 : hqbVar.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        xbb xbbVar = this.g;
        int iHashCode7 = (iHashCode6 + (xbbVar == null ? 0 : xbbVar.hashCode())) * 31;
        List list = this.h;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        l9d l9dVar = this.i;
        int iD = tb2.d(bjb.f((iHashCode8 + (l9dVar == null ? 0 : l9dVar.hashCode())) * 31, 31, this.j), 31, this.k);
        String str3 = this.l;
        int iHashCode9 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.m;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReceiptInfo(productIDs=");
        sb.append(this.a);
        sb.append(", purchaseTime=");
        sb.append(this.b);
        sb.append(", presentedOfferingContext=");
        sb.append(this.c);
        sb.append(", price=");
        sb.append(this.d);
        sb.append(", formattedPrice=");
        sb.append(this.e);
        sb.append(", currency=");
        sb.append(this.f);
        sb.append(", period=");
        sb.append(this.g);
        sb.append(", pricingPhases=");
        sb.append(this.h);
        sb.append(", replacementMode=");
        sb.append(this.i);
        sb.append(", platformProductIds=");
        sb.append(this.j);
        sb.append(", sdkOriginated=");
        sb.append(this.k);
        sb.append(", storeUserID=");
        sb.append(this.l);
        sb.append(", marketplace=");
        return tb2.p(sb, this.m, ')');
    }

    public rzc(List list, Long l, hqb hqbVar, Double d, String str, String str2, xbb xbbVar, List list2, l9d l9dVar, List list3, boolean z, String str3, String str4) {
        String str5;
        list.getClass();
        this.a = list;
        this.b = l;
        this.c = hqbVar;
        this.d = d;
        this.e = str;
        this.f = str2;
        this.g = xbbVar;
        this.h = list2;
        this.i = l9dVar;
        this.j = list3;
        this.k = z;
        this.l = str3;
        this.m = str4;
        String str6 = null;
        if (xbbVar != null && (str5 = xbbVar.u) != null && str5.length() != 0) {
            str6 = str5;
        }
        this.n = str6;
    }

    public /* synthetic */ rzc(List list, Long l, String str, String str2) {
        this(list, l, null, null, null, null, null, null, null, mp4.q, false, str, str2);
    }
}
