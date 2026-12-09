package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rk3 {
    public final long a;
    public final wh9 b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    public rk3(long j, wh9 wh9Var, int i, String str, String str2, String str3, long j2) {
        wh9Var.getClass();
        str.getClass();
        this.a = j;
        this.b = wh9Var;
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = j2;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.e;
    }

    public final String c() {
        return this.d;
    }

    public final long d() {
        return this.a;
    }

    public final wh9 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rk3)) {
            return false;
        }
        rk3 rk3Var = (rk3) obj;
        return this.a == rk3Var.a && this.b == rk3Var.b && this.c == rk3Var.c && e77.i(this.d, rk3Var.d) && e77.i(this.e, rk3Var.e) && e77.i(this.f, rk3Var.f) && this.g == rk3Var.g;
    }

    public final int f() {
        return this.c;
    }

    public final long g() {
        return this.g;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.c, fk2.e(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return Long.hashCode(this.g) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomMediaImageEntity(id=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", tmdbId=");
        sb.append(this.c);
        sb.append(", entityBackendId=");
        sb.append(this.d);
        tb2.A(sb, ", customPosterUrl=", this.e, ", customBackdropUrl=", this.f);
        sb.append(", updatedAt=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ rk3(int i, long j, wh9 wh9Var, String str, String str2, String str3) {
        this(0L, wh9Var, i, str, str2, str3, j);
    }
}
