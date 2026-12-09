package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nlf {
    public static final mlf Companion = new mlf();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ nlf(int i, String str, String str2, String str3) {
        if (6 != (i & 6)) {
            n7b.c0(i, 6, llf.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = "refresh_token";
        } else {
            this.a = str;
        }
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nlf)) {
            return false;
        }
        nlf nlfVar = (nlf) obj;
        return e77.i(this.a, nlfVar.a) && e77.i(this.b, nlfVar.b) && e77.i(this.c, nlfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("SimklRefreshRequest(grantType=", this.a, ", clientId=", this.b, ", refreshToken="), this.c, ")");
    }

    public nlf(String str) {
        this.a = "refresh_token";
        this.b = "dbbcb942926a2d40e049a88100da1a7cd8cbc6a3615cd92f24476b52e32ff85b";
        this.c = str;
    }
}
