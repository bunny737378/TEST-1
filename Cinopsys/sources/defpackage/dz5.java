package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dz5 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public dz5(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean a(gz5 gz5Var) {
        gz5Var.getClass();
        int iOrdinal = gz5Var.ordinal();
        if (iOrdinal == 0) {
            return this.c;
        }
        if (iOrdinal == 1) {
            return this.a || this.b;
        }
        if (iOrdinal == 2) {
            return this.d || this.e;
        }
        qp3.c();
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz5)) {
            return false;
        }
        dz5 dz5Var = (dz5) obj;
        return this.a == dz5Var.a && this.b == dz5Var.b && this.c == dz5Var.c && this.d == dz5Var.d && this.e == dz5Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("GlassInteractionSignals(rawHovered=", this.a, ", sourceHovered=", this.b, ", sourceFocused=");
        ee6.t(sbO, this.c, ", rawPressed=", this.d, ", sourcePressed=");
        return lra.r(sbO, this.e, ")");
    }
}
