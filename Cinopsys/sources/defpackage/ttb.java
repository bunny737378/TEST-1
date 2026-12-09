package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ttb {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    public ttb(int i, String str, int i2, String str2, String str3, String str4, long j) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = j;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ttb)) {
            return false;
        }
        ttb ttbVar = (ttb) obj;
        return this.a == ttbVar.a && e77.i(this.b, ttbVar.b) && this.c == ttbVar.c && e77.i(this.d, ttbVar.d) && e77.i(this.e, ttbVar.e) && e77.i(this.f, ttbVar.f) && this.g == ttbVar.g;
    }

    public final int f() {
        return this.a;
    }

    public final long g() {
        return this.g;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.c, bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return Long.hashCode(this.g) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("ProductionCompanyEntity(id=0, tmdbId=", this.a, ", mediaType=", this.b, ", companyId=");
        fk2.u(this.c, ", companyName=", this.d, ", logoPath=", sbS);
        tb2.A(sbS, this.e, ", originCountry=", this.f, ", updatedAt=");
        return cg5.q(sbS, this.g, ")");
    }
}
