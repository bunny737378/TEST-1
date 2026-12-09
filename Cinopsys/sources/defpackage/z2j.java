package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z2j {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final String h;
    public final long i;

    public z2j(int i, String str, int i2, String str2, String str3, String str4, int i3, String str5, long j) {
        str.getClass();
        str5.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = i3;
        this.h = str5;
        this.i = j;
    }

    public final String a() {
        return this.h;
    }

    public final int b() {
        return this.g;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.b;
    }

    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2j)) {
            return false;
        }
        z2j z2jVar = (z2j) obj;
        return this.a == z2jVar.a && e77.i(this.b, z2jVar.b) && this.c == z2jVar.c && this.d.equals(z2jVar.d) && e77.i(this.e, z2jVar.e) && this.f.equals(z2jVar.f) && this.g == z2jVar.g && e77.i(this.h, z2jVar.h) && this.i == z2jVar.i;
    }

    public final String f() {
        return this.d;
    }

    public final String g() {
        return this.f;
    }

    public final int h() {
        return this.a;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.c, bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        String str = this.e;
        return Long.hashCode(this.i) + bjb.e(bjb.b(this.g, bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31), 31, this.h);
    }

    public final long i() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("WatchProviderEntity(id=0, tmdbId=", this.a, ", mediaType=", this.b, ", providerId=");
        fk2.u(this.c, ", providerName=", this.d, ", logoPath=", sbS);
        tb2.A(sbS, this.e, ", providerType=", this.f, ", displayPriority=");
        fk2.u(this.g, ", countryCode=", this.h, ", updatedAt=", sbS);
        return cg5.q(sbS, this.i, ")");
    }
}
