package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x8 implements z8 {
    public final String a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public x8(String str, boolean z, String str2, boolean z2, String str3, boolean z3, boolean z4, boolean z5) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = z2;
        this.e = str3;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x8)) {
            return false;
        }
        x8 x8Var = (x8) obj;
        return e77.i(this.a, x8Var.a) && this.b == x8Var.b && e77.i(this.c, x8Var.c) && this.d == x8Var.d && e77.i(this.e, x8Var.e) && this.f == x8Var.f && this.g == x8Var.g && this.h == x8Var.h;
    }

    @Override // defpackage.z8
    public final String getTitle() {
        return this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + tb2.d(tb2.d(bjb.e(tb2.d(bjb.e(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Film(backendId=");
        sb.append(this.a);
        sb.append(", animeFilm=");
        sb.append(this.b);
        sb.append(", title=");
        bvc.x(this.c, ", newly=", ", playId=", sb, this.d);
        bvc.x(this.e, ", extrasStored=", ", rewatch=", sb, this.f);
        return lra.s(sb, this.g, ", countriesStored=", this.h, ")");
    }
}
