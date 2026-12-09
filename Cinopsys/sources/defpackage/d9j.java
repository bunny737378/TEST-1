package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d9j implements g8b {
    public static final c9j Companion = new c9j();
    public static final zj7[] h = {null, null, null, null, null, null, e77.H(ip7.t, new avi(12))};
    public final String a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final int e;
    public final xsf f;
    public final List g;

    public /* synthetic */ d9j(int i, String str, String str2, String str3, Boolean bool, int i2, xsf xsfVar, List list) {
        if (51 != (i & 51)) {
            n7b.c0(i, 51, b9j.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
        this.e = i2;
        this.f = xsfVar;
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
        if (!(obj instanceof d9j)) {
            return false;
        }
        d9j d9jVar = (d9j) obj;
        return e77.i(this.a, d9jVar.a) && e77.i(this.b, d9jVar.b) && e77.i(this.c, d9jVar.c) && e77.i(this.d, d9jVar.d) && this.e == d9jVar.e && e77.i(this.f, d9jVar.f) && e77.i(this.g, d9jVar.g);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.d;
        return this.g.hashCode() + ((this.f.hashCode() + ((((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.e) * 31)) * 31);
    }

    public final String toString() {
        return "WebViewComponent(url=" + this.a + ", id=" + this.b + ", name=" + this.c + ", visible=" + this.d + ", protocolVersion=" + this.e + ", size=" + this.f + ", overrides=" + this.g + ')';
    }
}
