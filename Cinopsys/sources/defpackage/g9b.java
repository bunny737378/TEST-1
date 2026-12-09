package defpackage;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class g9b {
    public static final z8b Companion = new z8b();
    public static final zj7[] n;
    public final List a;
    public final String b;
    public final c9b c;
    public final c9b d;
    public final Map e;
    public final boolean f;
    public final boolean g;
    public final URL h;
    public final URL i;
    public final v8b j;
    public final Map k;
    public final List l;
    public final String m;

    static {
        gq9 gq9Var = new gq9((byte) 20);
        ip7 ip7Var = ip7.t;
        n = new zj7[]{e77.H(ip7Var, gq9Var), null, null, null, e77.H(ip7Var, new gq9((byte) 21)), null, null, null, null, null, e77.H(ip7Var, new gq9((byte) 22)), e77.H(ip7Var, new gq9((byte) 23)), null};
    }

    public /* synthetic */ g9b(int i, List list, String str, c9b c9bVar, c9b c9bVar2, Map map, boolean z, boolean z2, URL url, URL url2, v8b v8bVar, Map map2, List list2, String str2) {
        if (512 != (i & 512)) {
            n7b.c0(i, 512, s8b.a.e());
            throw null;
        }
        this.a = (i & 1) == 0 ? mp4.q : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = c9bVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = c9bVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = map;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = true;
        } else {
            this.g = z2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = url;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = url2;
        }
        this.j = v8bVar;
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = map2;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = list2;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g9b)) {
            return false;
        }
        g9b g9bVar = (g9b) obj;
        return e77.i(this.a, g9bVar.a) && e77.i(this.b, g9bVar.b) && e77.i(this.c, g9bVar.c) && e77.i(this.d, g9bVar.d) && e77.i(this.e, g9bVar.e) && this.f == g9bVar.f && this.g == g9bVar.g && e77.i(this.h, g9bVar.h) && e77.i(this.i, g9bVar.i) && e77.i(this.j, g9bVar.j) && e77.i(this.k, g9bVar.k) && e77.i(this.l, g9bVar.l) && e77.i(this.m, g9bVar.m);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        c9b c9bVar = this.c;
        int iHashCode3 = (iHashCode2 + (c9bVar == null ? 0 : c9bVar.hashCode())) * 31;
        c9b c9bVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (c9bVar2 == null ? 0 : c9bVar2.hashCode())) * 31;
        Map map = this.e;
        int iD = tb2.d(tb2.d((iHashCode4 + (map == null ? 0 : map.hashCode())) * 31, 31, this.f), 31, this.g);
        URL url = this.h;
        int iHashCode5 = (iD + (url == null ? 0 : url.hashCode())) * 31;
        URL url2 = this.i;
        int iHashCode6 = (this.j.hashCode() + ((iHashCode5 + (url2 == null ? 0 : url2.hashCode())) * 31)) * 31;
        Map map2 = this.k;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List list = this.l;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.m;
        return iHashCode8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(packageIds=");
        sb.append(this.a);
        sb.append(", defaultPackage=");
        sb.append(this.b);
        sb.append(", imagesWebp=");
        sb.append(this.c);
        sb.append(", legacyImages=");
        sb.append(this.d);
        sb.append(", imagesByTier=");
        sb.append(this.e);
        sb.append(", blurredBackgroundImage=");
        sb.append(this.f);
        sb.append(", displayRestorePurchases=");
        sb.append(this.g);
        sb.append(", termsOfServiceURL=");
        sb.append(this.h);
        sb.append(", privacyURL=");
        sb.append(this.i);
        sb.append(", colors=");
        sb.append(this.j);
        sb.append(", colorsByTier=");
        sb.append(this.k);
        sb.append(", tiers=");
        sb.append(this.l);
        sb.append(", defaultTier=");
        return tb2.p(sb, this.m, ')');
    }
}
