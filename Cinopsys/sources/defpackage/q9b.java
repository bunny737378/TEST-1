package defpackage;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class q9b {
    public static final r8b Companion = new r8b();
    public static final zj7[] j;
    public final String a;
    public final String b;
    public final g9b c;
    public final URL d;
    public final int e;
    public final Map f;
    public final Map g;
    public final List h;
    public final String i;

    static {
        gq9 gq9Var = new gq9((byte) 18);
        ip7 ip7Var = ip7.t;
        j = new zj7[]{null, null, null, null, null, e77.H(ip7Var, gq9Var), e77.H(ip7Var, new gq9((byte) 19)), null, null};
    }

    public /* synthetic */ q9b(int i, String str, String str2, g9b g9bVar, URL url, int i2, Map map, Map map2, List list, String str3) {
        if (46 != (i & 46)) {
            n7b.c0(i, 46, q8b.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = str2;
        this.c = g9bVar;
        this.d = url;
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i2;
        }
        this.f = map;
        if ((i & 64) == 0) {
            this.g = np4.q;
        } else {
            this.g = map2;
        }
        if ((i & 128) == 0) {
            this.h = mp4.q;
        } else {
            this.h = list;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9b)) {
            return false;
        }
        q9b q9bVar = (q9b) obj;
        return e77.i(this.a, q9bVar.a) && e77.i(this.b, q9bVar.b) && e77.i(this.c, q9bVar.c) && e77.i(this.d, q9bVar.d) && this.e == q9bVar.e && e77.i(this.f, q9bVar.f) && e77.i(this.g, q9bVar.g) && e77.i(this.h, q9bVar.h) && e77.i(this.i, q9bVar.i);
    }

    public final int hashCode() {
        String str = this.a;
        int iF = bjb.f(bvc.f(bvc.f((((this.d.hashCode() + ((this.c.hashCode() + bjb.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31)) * 31) + this.e) * 31, 31, this.f), 31, this.g), 31, this.h);
        String str2 = this.i;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaywallData(id=");
        sb.append(this.a);
        sb.append(", templateName=");
        sb.append(this.b);
        sb.append(", config=");
        sb.append(this.c);
        sb.append(", assetBaseURL=");
        sb.append(this.d);
        sb.append(", revision=");
        sb.append(this.e);
        sb.append(", localization=");
        sb.append(this.f);
        sb.append(", localizationByTier=");
        sb.append(this.g);
        sb.append(", zeroDecimalPlaceCountries=");
        sb.append(this.h);
        sb.append(", defaultLocale=");
        return tb2.p(sb, this.i, ')');
    }
}
