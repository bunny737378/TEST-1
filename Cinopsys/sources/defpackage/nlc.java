package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nlc {
    public final wv0 a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public nlc(wv0 wv0Var, String str, boolean z, boolean z2) {
        wv0Var.getClass();
        this.a = wv0Var;
        this.b = z;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nlc)) {
            return false;
        }
        nlc nlcVar = (nlc) obj;
        return this.a == nlcVar.a && this.b == nlcVar.b && e77.i(this.c, nlcVar.c) && this.d == nlcVar.d;
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "QrProfile(backend=" + this.a + ", signedIn=" + this.b + ", userSlug=" + this.c + ", isPrivate=" + this.d + ")";
    }
}
