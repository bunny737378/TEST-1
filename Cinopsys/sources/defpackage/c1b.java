package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c1b implements g8b {
    public static final b1b Companion = new b1b();
    public static final zj7[] h = {null, null, null, null, null, null, e77.H(ip7.t, new gq9(14))};
    public final String a;
    public final boolean b;
    public final f4g c;
    public final jfc d;
    public final String e;
    public final Boolean f;
    public final List g;

    public /* synthetic */ c1b(int i, String str, boolean z, f4g f4gVar, jfc jfcVar, String str2, Boolean bool, List list) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, a1b.a.e());
            throw null;
        }
        this.a = str;
        this.b = z;
        this.c = f4gVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = jfcVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
        if ((i & 64) == 0) {
            this.g = mp4.q;
        } else {
            this.g = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1b)) {
            return false;
        }
        c1b c1bVar = (c1b) obj;
        return e77.i(this.a, c1bVar.a) && this.b == c1bVar.b && e77.i(this.c, c1bVar.c) && e77.i(this.d, c1bVar.d) && e77.i(this.e, c1bVar.e) && e77.i(this.f, c1bVar.f) && e77.i(this.g, c1bVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + tb2.d(this.a.hashCode() * 31, 31, this.b)) * 31;
        jfc jfcVar = this.d;
        int iHashCode2 = (iHashCode + (jfcVar == null ? 0 : jfcVar.a.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f;
        return this.g.hashCode() + ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PackageComponent(packageId=" + this.a + ", isSelectedByDefault=" + this.b + ", stack=" + this.c + ", playStoreOffer=" + this.d + ", name=" + this.e + ", visible=" + this.f + ", overrides=" + this.g + ')';
    }
}
