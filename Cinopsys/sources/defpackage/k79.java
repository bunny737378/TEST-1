package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k79 implements w1d {
    public static final j79 Companion = new j79();
    public final String a;
    public final Long b;
    public final String c;

    public /* synthetic */ k79(int i, Long l, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, i79.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    @Override // defpackage.w1d
    public final long a() {
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Long l = this.b;
        return ((l != null ? l.longValue() : 2592000L) * 1000) + jA;
    }

    @Override // defpackage.w1d
    public final String b() {
        return this.c;
    }

    @Override // defpackage.w1d
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k79)) {
            return false;
        }
        k79 k79Var = (k79) obj;
        return e77.i(this.a, k79Var.a) && e77.i(this.b, k79Var.b) && e77.i(this.c, k79Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistTokenResponse(accessToken=");
        sb.append(this.a);
        sb.append(", expiresIn=");
        sb.append(this.b);
        sb.append(", refreshToken=");
        return tb2.q(sb, this.c, ")");
    }
}
