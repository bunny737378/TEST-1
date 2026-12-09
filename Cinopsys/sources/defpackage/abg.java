package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class abg {
    public final String a;
    public final String b;
    public final long c;

    public abg(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof abg)) {
            return false;
        }
        abg abgVar = (abg) obj;
        return this.a.equals(abgVar.a) && this.b.equals(abgVar.b) && this.c == abgVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return cg5.q(tb2.t("StoredToken(accessToken=", this.a, ", refreshToken=", this.b, ", expiresAtMillis="), this.c, ")");
    }
}
