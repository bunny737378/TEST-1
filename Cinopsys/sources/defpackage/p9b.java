package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class p9b {
    public static final i9b Companion = new i9b();
    public static final zj7[] m;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final String k;
    public final Map l;

    static {
        gq9 gq9Var = new gq9((byte) 25);
        ip7 ip7Var = ip7.t;
        m = new zj7[]{null, null, null, null, null, null, null, null, null, e77.H(ip7Var, gq9Var), null, e77.H(ip7Var, new gq9((byte) 26))};
    }

    public /* synthetic */ p9b(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, String str10, Map map) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, h9b.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str7;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str8;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str9;
        }
        if ((i & 512) == 0) {
            this.j = mp4.q;
        } else {
            this.j = list;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str10;
        }
        this.l = (i & 2048) == 0 ? np4.q : map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9b)) {
            return false;
        }
        p9b p9bVar = (p9b) obj;
        return e77.i(this.a, p9bVar.a) && e77.i(this.b, p9bVar.b) && e77.i(this.c, p9bVar.c) && e77.i(this.d, p9bVar.d) && e77.i(this.e, p9bVar.e) && e77.i(this.f, p9bVar.f) && e77.i(this.g, p9bVar.g) && e77.i(this.h, p9bVar.h) && e77.i(this.i, p9bVar.i) && e77.i(this.j, p9bVar.j) && e77.i(this.k, p9bVar.k) && e77.i(this.l, p9bVar.l);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iE = bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iF = bjb.f((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.j);
        String str8 = this.k;
        return this.l.hashCode() + ((iF + (str8 != null ? str8.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LocalizedConfiguration(title=" + this.a + ", subtitle=" + this.b + ", callToAction=" + this.c + ", callToActionWithIntroOffer=" + this.d + ", callToActionWithMultipleIntroOffers=" + this.e + ", offerDetails=" + this.f + ", offerDetailsWithIntroOffer=" + this.g + ", offerDetailsWithMultipleIntroOffers=" + this.h + ", offerName=" + this.i + ", features=" + this.j + ", tierName=" + this.k + ", offerOverrides=" + this.l + ')';
    }
}
