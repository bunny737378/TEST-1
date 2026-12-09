package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fw5 {
    public final long a;
    public final int b;
    public final String c;
    public final int d;
    public final String e;
    public final long f;

    public fw5(long j, int i, String str, int i2, String str2, long j2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = i2;
        this.e = str2;
        this.f = j2;
    }

    public final int a() {
        return this.d;
    }

    public final String b() {
        return this.e;
    }

    public final long c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fw5)) {
            return false;
        }
        fw5 fw5Var = (fw5) obj;
        return this.a == fw5Var.a && this.b == fw5Var.b && e77.i(this.c, fw5Var.c) && this.d == fw5Var.d && e77.i(this.e, fw5Var.e) && this.f == fw5Var.f;
    }

    public final long f() {
        return this.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + bjb.e(bjb.b(this.d, bjb.e(bjb.b(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbP = fk2.p(this.b, this.a, "GenreEntity(id=", ", tmdbId=");
        sbP.append(", mediaType=");
        sbP.append(this.c);
        sbP.append(", genreId=");
        sbP.append(this.d);
        sbP.append(", genreName=");
        sbP.append(this.e);
        sbP.append(", updatedAt=");
        return cg5.q(sbP, this.f, ")");
    }

    public /* synthetic */ fw5(int i, int i2, long j, String str, String str2) {
        this(0L, i, str, i2, str2, j);
    }
}
