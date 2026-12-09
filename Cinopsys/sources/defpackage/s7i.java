package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s7i {
    public static final r7i Companion = new r7i();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ s7i(String str, int i, String str2, String str3, String str4) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, q7i.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = "refresh_token";
        } else {
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s7i)) {
            return false;
        }
        s7i s7iVar = (s7i) obj;
        return e77.i(this.a, s7iVar.a) && e77.i(this.b, s7iVar.b) && e77.i(this.c, s7iVar.c) && e77.i(this.d, s7iVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return cg5.r(tb2.t("TraktRefreshTokenRequest(refreshToken=", this.a, ", clientId=", this.b, ", redirectUri="), this.c, ", grantType=", this.d, ")");
    }

    public s7i(String str) {
        this.a = str;
        this.b = "63e1b6124746c9cb7510327722ea48579f667417641b37802b217ab7b142896e";
        this.c = "https://cinopsysapp.com/auth/trakt";
        this.d = "refresh_token";
    }
}
