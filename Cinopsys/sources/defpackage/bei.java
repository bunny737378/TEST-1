package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bei {
    public static final aei Companion = new aei();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ bei(int i, String str, String str2, String str3, String str4, String str5) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, zdi.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = "authorization_code";
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bei)) {
            return false;
        }
        bei beiVar = (bei) obj;
        return e77.i(this.a, beiVar.a) && e77.i(this.b, beiVar.b) && e77.i(this.c, beiVar.c) && e77.i(this.d, beiVar.d) && e77.i(this.e, beiVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktTokenRequest(code=", this.a, ", clientId=", this.b, ", redirectUri=");
        tb2.A(sbT, this.c, ", grantType=", this.d, ", codeVerifier=");
        return tb2.q(sbT, this.e, ")");
    }

    public bei(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = "63e1b6124746c9cb7510327722ea48579f667417641b37802b217ab7b142896e";
        this.c = "https://cinopsysapp.com/auth/trakt";
        this.d = "authorization_code";
        this.e = str2;
    }
}
