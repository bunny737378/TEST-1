package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d19 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public d19(boolean z, int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final boolean d() {
        return this.e;
    }

    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d19)) {
            return false;
        }
        d19 d19Var = (d19) obj;
        return this.a == d19Var.a && this.b == d19Var.b && this.c == d19Var.c && this.d == d19Var.d && this.e == d19Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PushTotals(synced=", ", failed=", ", cleanedUp=");
        lra.B(sbS, this.c, ", pruned=", this.d, ", rateLimited=");
        return lra.r(sbS, this.e, ")");
    }

    public /* synthetic */ d19(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }
}
