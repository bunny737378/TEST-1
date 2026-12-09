package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h3k implements w1d {
    public static final g3k Companion = new g3k();
    public final String a;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;

    public /* synthetic */ h3k(int i, Long l, String str, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, f3k.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
    }

    @Override // defpackage.w1d
    public final long a() {
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Long l = this.c;
        return ((l != null ? l.longValue() : 604800L) * 1000) + jA;
    }

    @Override // defpackage.w1d
    public final String b() {
        String str = this.d;
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        String str2 = this.e;
        if (str2 == null || xcg.X0(str2)) {
            return null;
        }
        return str2;
    }

    @Override // defpackage.w1d
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3k)) {
            return false;
        }
        h3k h3kVar = (h3k) obj;
        return e77.i(this.a, h3kVar.a) && e77.i(this.b, h3kVar.b) && e77.i(this.c, h3kVar.c) && e77.i(this.d, h3kVar.d) && e77.i(this.e, h3kVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrTokenResponse(accessToken=", this.a, ", tokenType=", this.b, ", expiresIn=");
        sbT.append(this.c);
        sbT.append(", refreshTokenField=");
        sbT.append(this.d);
        sbT.append(", newRefreshToken=");
        return tb2.q(sbT, this.e, ")");
    }
}
