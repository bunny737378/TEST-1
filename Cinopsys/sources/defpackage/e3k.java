package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e3k {
    public static final d3k Companion = new d3k();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ e3k(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, c3k.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3k)) {
            return false;
        }
        e3k e3kVar = (e3k) obj;
        return e77.i(this.a, e3kVar.a) && e77.i(this.b, e3kVar.b) && e77.i(this.c, e3kVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("WetrakrTokenRequest(clientId=", this.a, ", code=", this.b, ", codeVerifier="), this.c, ")");
    }

    public e3k(String str, String str2) {
        str.getClass();
        this.a = "3ad887f906190ffab2081b3de74fa6c3";
        this.b = str;
        this.c = str2;
    }
}
