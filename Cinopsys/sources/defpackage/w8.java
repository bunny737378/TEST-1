package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w8 implements z8 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final boolean e;
    public final String f;
    public final boolean g;
    public final boolean h;

    public w8(String str, int i, int i2, String str2, boolean z, String str3, boolean z2, boolean z3) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = z2;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8)) {
            return false;
        }
        w8 w8Var = (w8) obj;
        return e77.i(this.a, w8Var.a) && this.b == w8Var.b && this.c == w8Var.c && e77.i(this.d, w8Var.d) && this.e == w8Var.e && e77.i(this.f, w8Var.f) && this.g == w8Var.g && this.h == w8Var.h;
    }

    @Override // defpackage.z8
    public final String getTitle() {
        return this.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + tb2.d(bjb.e(tb2.d(bjb.e(bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("Episode(showBackendId=", this.b, this.a, ", season=", ", episode=");
        fk2.u(this.c, ", title=", this.d, ", newly=", sbN);
        bjb.A(", playId=", this.f, ", rewatch=", sbN, this.e);
        return lra.s(sbN, this.g, ", countriesStored=", this.h, ")");
    }
}
