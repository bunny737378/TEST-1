package defpackage;

import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class pyi {
    public static final oyi Companion = new oyi();
    public final int a;
    public final int b;
    public final URL c;
    public final w92 d;
    public final URL e;
    public final w92 f;

    public /* synthetic */ pyi(int i, dli dliVar, dli dliVar2, URL url, w92 w92Var, URL url2, w92 w92Var2) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, nyi.a.e());
            throw null;
        }
        this.a = dliVar.q;
        this.b = dliVar2.q;
        this.c = url;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = w92Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = url2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = w92Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pyi)) {
            return false;
        }
        pyi pyiVar = (pyi) obj;
        return this.a == pyiVar.a && this.b == pyiVar.b && e77.i(this.c, pyiVar.c) && e77.i(this.d, pyiVar.d) && e77.i(this.e, pyiVar.e) && e77.i(this.f, pyiVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (((this.a * 31) + this.b) * 31)) * 31;
        w92 w92Var = this.d;
        int iHashCode2 = (iHashCode + (w92Var == null ? 0 : w92Var.hashCode())) * 31;
        URL url = this.e;
        int iHashCode3 = (iHashCode2 + (url == null ? 0 : url.hashCode())) * 31;
        w92 w92Var2 = this.f;
        return iHashCode3 + (w92Var2 != null ? w92Var2.hashCode() : 0);
    }

    public final String toString() {
        return "VideoUrls(width=" + ((Object) dli.a(this.a)) + ", height=" + ((Object) dli.a(this.b)) + ", url=" + this.c + ", checksum=" + this.d + ", urlLowRes=" + this.e + ", checksumLowRes=" + this.f + ')';
    }
}
