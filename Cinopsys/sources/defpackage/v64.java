package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v64 {
    public final boolean a;
    public final boolean b;
    public final z0e c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final byte g;
    public final float h;
    public final float i;
    public final float j;

    public v64(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z0e.q;
        this.d = z3;
        this.e = z4;
        this.f = "";
        this.g = (byte) 2;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v64)) {
            return false;
        }
        v64 v64Var = (v64) obj;
        if (this.a != v64Var.a || this.b != v64Var.b || this.c != v64Var.c || this.d != v64Var.d || this.e != v64Var.e || this.g != v64Var.g || !cf4.c(this.h, v64Var.h) || !cf4.c(this.i, v64Var.i)) {
            return false;
        }
        float f = v64Var.j;
        float f2 = this.j;
        return (Float.isNaN(f2) && Float.isNaN(f)) || f2 == f;
    }

    public final int hashCode() {
        return fk2.b(this.j, fk2.b(this.i, fk2.b(this.h, (tb2.d(tb2.d((this.c.hashCode() + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e) + this.g) * 961, 31), 31), 31);
    }

    public v64(int i) {
        this(true, true, (i & 4) != 0, true);
    }
}
