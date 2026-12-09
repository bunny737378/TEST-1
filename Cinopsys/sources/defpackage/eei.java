package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eei {
    public static final dei Companion = new dei();
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final long f;

    public /* synthetic */ eei(int i, long j, long j2, String str, String str2, String str3, String str4) {
        if (63 != (i & 63)) {
            n7b.c0(i, 63, cei.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.f = j2;
    }

    public final String a() {
        return this.a;
    }

    public final long b() {
        return (this.f + this.c) * 1000;
    }

    public final String c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eei)) {
            return false;
        }
        eei eeiVar = (eei) obj;
        return e77.i(this.a, eeiVar.a) && e77.i(this.b, eeiVar.b) && this.c == eeiVar.c && e77.i(this.d, eeiVar.d) && e77.i(this.e, eeiVar.e) && this.f == eeiVar.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + bjb.e(bjb.e(bjb.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktTokenResponse(accessToken=", this.a, ", tokenType=", this.b, ", expiresIn=");
        sbT.append(this.c);
        sbT.append(", refreshToken=");
        sbT.append(this.d);
        sbT.append(", scope=");
        sbT.append(this.e);
        sbT.append(", createdAt=");
        return cg5.q(sbT, this.f, ")");
    }
}
