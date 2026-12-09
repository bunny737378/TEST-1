package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class z0b {
    public final String a;
    public final h1b b;
    public final oag c;
    public final hqb d;
    public final URL e;

    public z0b(String str, h1b h1bVar, oag oagVar, hqb hqbVar, URL url) {
        h1bVar.getClass();
        oagVar.getClass();
        this.a = str;
        this.b = h1bVar;
        this.c = oagVar;
        this.d = hqbVar;
        this.e = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0b)) {
            return false;
        }
        z0b z0bVar = (z0b) obj;
        return this.a.equals(z0bVar.a) && this.b == z0bVar.b && e77.i(this.c, z0bVar.c) && this.d.equals(z0bVar.d) && e77.i(this.e, z0bVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        URL url = this.e;
        return iHashCode + (url == null ? 0 : url.hashCode());
    }

    public final String toString() {
        return "Package(identifier=" + this.a + ", packageType=" + this.b + ", product=" + this.c + ", presentedOfferingContext=" + this.d + ", webCheckoutURL=" + this.e + ')';
    }
}
