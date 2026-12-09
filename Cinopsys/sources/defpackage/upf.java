package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class upf {
    public static final tpf Companion = new tpf();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ upf(int i, String str, String str2, String str3, String str4, String str5) {
        if (30 != (i & 30)) {
            n7b.c0(i, 30, spf.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = "authorization_code";
        } else {
            this.a = str;
        }
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upf)) {
            return false;
        }
        upf upfVar = (upf) obj;
        return e77.i(this.a, upfVar.a) && e77.i(this.b, upfVar.b) && e77.i(this.c, upfVar.c) && e77.i(this.d, upfVar.d) && e77.i(this.e, upfVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklTokenRequest(grantType=", this.a, ", code=", this.b, ", clientId=");
        tb2.A(sbT, this.c, ", codeVerifier=", this.d, ", redirectUri=");
        return tb2.q(sbT, this.e, ")");
    }

    public upf(String str, String str2) {
        str.getClass();
        this.a = "authorization_code";
        this.b = str;
        this.c = "dbbcb942926a2d40e049a88100da1a7cd8cbc6a3615cd92f24476b52e32ff85b";
        this.d = str2;
        this.e = "https://cinopsysapp.com/auth/simkl";
    }
}
