package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class gw6 {
    public static final fw6 Companion = new fw6();
    public final URL a;
    public final URL b;
    public final URL c;
    public final int d;
    public final int e;

    public /* synthetic */ gw6(int i, URL url, URL url2, URL url3, dli dliVar, dli dliVar2) {
        if (31 != (i & 31)) {
            n7b.c0(i, 31, ew6.a.e());
            throw null;
        }
        this.a = url;
        this.b = url2;
        this.c = url3;
        this.d = dliVar.q;
        this.e = dliVar2.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw6)) {
            return false;
        }
        gw6 gw6Var = (gw6) obj;
        return e77.i(this.a, gw6Var.a) && e77.i(this.b, gw6Var.b) && e77.i(this.c, gw6Var.c) && this.d == gw6Var.d && this.e == gw6Var.e;
    }

    public final int hashCode() {
        return ((((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        return "ImageUrls(original=" + this.a + ", webp=" + this.b + ", webpLowRes=" + this.c + ", width=" + ((Object) dli.a(this.d)) + ", height=" + ((Object) dli.a(this.e)) + ')';
    }
}
