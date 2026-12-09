package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ngc {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final int g;
    public final long h;

    public ngc(long j, String str, String str2, int i, String str3, String str4, int i2, long j2) {
        bjb.z(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = i2;
        this.h = j2;
    }

    public final String a() {
        return this.f;
    }

    public final int b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ngc)) {
            return false;
        }
        ngc ngcVar = (ngc) obj;
        return this.a == ngcVar.a && e77.i(this.b, ngcVar.b) && e77.i(this.c, ngcVar.c) && this.d == ngcVar.d && e77.i(this.e, ngcVar.e) && e77.i(this.f, ngcVar.f) && this.g == ngcVar.g && this.h == ngcVar.h;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.d, bjb.e(bjb.e(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
        String str = this.f;
        return Long.hashCode(this.h) + bjb.b(this.g, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "ProviderCatalogEntity(id=", ", countryCode=", this.b);
        sbJ.append(", mediaType=");
        sbJ.append(this.c);
        sbJ.append(", providerId=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", providerName=", this.e, ", logoPath=", this.f);
        sbJ.append(", displayPriority=");
        sbJ.append(this.g);
        sbJ.append(", updatedAt=");
        return cg5.q(sbJ, this.h, ")");
    }
}
