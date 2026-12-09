package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yt6 implements uc2 {
    public static final xt6 Companion = new xt6();
    public static final zj7[] h;
    public final int a;
    public final wh9 b;
    public final dw6 c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;

    static {
        rm5 rm5Var = new rm5((byte) 16);
        ip7 ip7Var = ip7.t;
        h = new zj7[]{null, e77.H(ip7Var, rm5Var), e77.H(ip7Var, new rm5((byte) 17)), null, null, null, null};
    }

    public /* synthetic */ yt6(int i, int i2, wh9 wh9Var, dw6 dw6Var, int i3, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, wt6.a.e());
            throw null;
        }
        this.a = i2;
        this.b = wh9Var;
        this.c = dw6Var;
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt6)) {
            return false;
        }
        yt6 yt6Var = (yt6) obj;
        return this.a == yt6Var.a && this.b == yt6Var.b && this.c == yt6Var.c && this.d == yt6Var.d && e77.i(this.e, yt6Var.e) && e77.i(this.f, yt6Var.f) && e77.i(this.g, yt6Var.g);
    }

    public final int hashCode() {
        int iB = bjb.b(this.d, (this.c.hashCode() + fk2.e(this.b, Integer.hashCode(this.a) * 31, 31)) * 31, 31);
        String str = this.e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDetailKey(tmdbId=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", imageType=");
        sb.append(this.c);
        sb.append(", startIndex=");
        sb.append(this.d);
        sb.append(", entityBackendId=");
        tb2.A(sb, this.e, ", imageUrl=", this.f, ", seedUrl=");
        return tb2.q(sb, this.g, ")");
    }

    public yt6(int i, wh9 wh9Var, dw6 dw6Var, int i2, String str, String str2, String str3, int i3) {
        i2 = (i3 & 8) != 0 ? 0 : i2;
        str = (i3 & 16) != 0 ? null : str;
        str2 = (i3 & 32) != 0 ? null : str2;
        str3 = (i3 & 64) != 0 ? null : str3;
        wh9Var.getClass();
        this.a = i;
        this.b = wh9Var;
        this.c = dw6Var;
        this.d = i2;
        this.e = str;
        this.f = str2;
        this.g = str3;
    }
}
