package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kj9 {
    public final gj9 a;
    public final mx6 b;
    public final tdb c;
    public final int d;
    public final int e;
    public final deb f;
    public final mx6 g;
    public final ne6 h;

    public kj9(gj9 gj9Var, mx6 mx6Var, tdb tdbVar, int i, int i2, deb debVar, mx6 mx6Var2, ne6 ne6Var) {
        mx6Var.getClass();
        tdbVar.getClass();
        mx6Var2.getClass();
        ne6Var.getClass();
        this.a = gj9Var;
        this.b = mx6Var;
        this.c = tdbVar;
        this.d = i;
        this.e = i2;
        this.f = debVar;
        this.g = mx6Var2;
        this.h = ne6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj9)) {
            return false;
        }
        kj9 kj9Var = (kj9) obj;
        return this.a.equals(kj9Var.a) && e77.i(this.b, kj9Var.b) && e77.i(this.c, kj9Var.c) && this.d == kj9Var.d && this.e == kj9Var.e && this.f.equals(kj9Var.f) && e77.i(this.g, kj9Var.g) && e77.i(this.h, kj9Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + fk2.d(this.g, (this.f.hashCode() + bjb.b(this.e, bjb.b(this.d, fk2.f(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "MemoryDayUi(bucket=" + this.a + ", groups=" + this.b + ", runs=" + this.c + ", minutes=" + this.d + ", titles=" + this.e + ", favourites=" + this.f + ", posters=" + this.g + ", hero=" + this.h + ")";
    }
}
