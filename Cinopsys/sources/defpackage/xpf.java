package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xpf implements w1d {
    public static final wpf Companion = new wpf();
    public final String a;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;

    public /* synthetic */ xpf(int i, Long l, String str, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, vpf.a.e());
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
        return this.d;
    }

    @Override // defpackage.w1d
    public final String c() {
        return this.a;
    }

    public final boolean d() {
        String str = this.e;
        return str == null || xcg.K0(str, "media:write", false);
    }

    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpf)) {
            return false;
        }
        xpf xpfVar = (xpf) obj;
        return e77.i(this.a, xpfVar.a) && e77.i(this.b, xpfVar.b) && e77.i(this.c, xpfVar.c) && e77.i(this.d, xpfVar.d) && e77.i(this.e, xpfVar.e);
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
        StringBuilder sbT = tb2.t("SimklTokenResponse(accessToken=", this.a, ", tokenType=", this.b, ", expiresIn=");
        sbT.append(this.c);
        sbT.append(", refreshToken=");
        sbT.append(this.d);
        sbT.append(", scope=");
        return tb2.q(sbT, this.e, ")");
    }
}
