package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k16 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public k16(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k16)) {
            return false;
        }
        k16 k16Var = (k16) obj;
        return this.a == k16Var.a && this.b == k16Var.b && this.c == k16Var.c && this.d == k16Var.d && this.e == k16Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("GlassStageAvailability(blur=", this.a, ", depth=", this.b, ", optical=");
        ee6.t(sbO, this.c, ", detail=", this.d, ", rim=");
        return lra.r(sbO, this.e, ")");
    }
}
