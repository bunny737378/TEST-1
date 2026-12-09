package defpackage;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class jek {
    public static final iek Companion = new iek();
    public static final zj7[] p = {null, null, null, null, null, e77.H(ip7.t, new o2k((byte) 15)), null, null, null, null, null, null, null, null, null};
    public final String a;
    public final String b;
    public final int c;
    public final URL d;
    public final wy2 e;
    public final Map f;
    public final String g;
    public final pb7 h;
    public final String i;
    public final List j;
    public final g15 k;
    public final zsb l;
    public final boolean m;
    public final Map n;
    public final Map o;

    public jek(int i, String str, String str2, int i2, URL url, wy2 wy2Var, Map map, String str3, pb7 pb7Var, String str4, List list, g15 g15Var, zsb zsbVar, boolean z, Map map2, Map map3) {
        if (58 != (i & 58)) {
            n7b.c0(i, 58, hek.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i2;
        }
        this.d = url;
        this.e = wy2Var;
        this.f = map;
        if ((i & 64) == 0) {
            lx3 lx3Var = lx3.a;
            this.g = "en";
        } else {
            this.g = str3;
        }
        int i3 = i & 128;
        np4 np4Var = np4.q;
        if (i3 == 0) {
            this.h = new pb7(np4Var);
        } else {
            this.h = pb7Var;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str4;
        }
        if ((i & 512) == 0) {
            this.j = mp4.q;
        } else {
            this.j = list;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = g15Var;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = zsbVar;
        }
        this.m = (i & 4096) == 0 ? true : z;
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = map2;
        }
        if ((i & 16384) == 0) {
            this.o = np4Var;
        } else {
            this.o = map3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jek)) {
            return false;
        }
        jek jekVar = (jek) obj;
        return e77.i(this.a, jekVar.a) && e77.i(this.b, jekVar.b) && this.c == jekVar.c && e77.i(this.d, jekVar.d) && e77.i(this.e, jekVar.e) && e77.i(this.f, jekVar.f) && e77.i(this.g, jekVar.g) && e77.i(this.h, jekVar.h) && e77.i(this.i, jekVar.i) && e77.i(this.j, jekVar.j) && e77.i(this.k, jekVar.k) && e77.i(this.l, jekVar.l) && this.m == jekVar.m && e77.i(this.n, jekVar.n) && e77.i(this.o, jekVar.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iF = bvc.f(bjb.e(bvc.f((this.e.a.hashCode() + ((this.d.hashCode() + bjb.b(this.c, bjb.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h.q);
        String str2 = this.i;
        int iF2 = bjb.f((iF + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.j);
        g15 g15Var = this.k;
        int iHashCode = (iF2 + (g15Var == null ? 0 : g15Var.hashCode())) * 31;
        zsb zsbVar = this.l;
        int iD = tb2.d((iHashCode + (zsbVar == null ? 0 : zsbVar.hashCode())) * 31, 31, this.m);
        Map map = this.n;
        return this.o.hashCode() + ((iD + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WorkflowScreen(name=" + this.a + ", templateName=" + this.b + ", revision=" + this.c + ", assetBaseURL=" + this.d + ", componentsConfig=" + this.e + ", componentsLocalizations=" + this.f + ", defaultLocaleIdentifier=" + ((Object) od8.a(this.g)) + ", config=" + this.h + ", offeringIdentifier=" + this.i + ", zeroDecimalPlaceCountries=" + this.j + ", exitOffers=" + this.k + ", productChangeConfig=" + this.l + ", automaticallyScaleFontSize=" + this.m + ", stateDeclarations=" + this.n + ", componentsVideoLocalizations=" + this.o + ')';
    }
}
