package defpackage;

import java.net.URL;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ila {
    public final String a;
    public final String b;
    public final Map c;
    public final ArrayList d;
    public final q9b e;
    public final URL f;

    public ila(String str, String str2, Map map, ArrayList arrayList, q9b q9bVar, URL url) {
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = arrayList;
        this.e = q9bVar;
        this.f = url;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ila)) {
            return false;
        }
        ila ilaVar = (ila) obj;
        return this.a.equals(ilaVar.a) && this.b.equals(ilaVar.b) && this.c.equals(ilaVar.c) && this.d.equals(ilaVar.d) && e77.i(this.e, ilaVar.e) && e77.i(this.f, ilaVar.f);
    }

    public final int hashCode() {
        int iG = ee6.g(this.d, bvc.f(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
        q9b q9bVar = this.e;
        int iHashCode = (iG + (q9bVar == null ? 0 : q9bVar.hashCode())) * 961;
        URL url = this.f;
        return iHashCode + (url != null ? url.hashCode() : 0);
    }

    public final String toString() {
        return "Offering(identifier=" + this.a + ", serverDescription=" + this.b + ", metadata=" + this.c + ", availablePackages=" + this.d + ", paywall=" + this.e + ", paywallComponents=null, webCheckoutURL=" + this.f + ')';
    }
}
