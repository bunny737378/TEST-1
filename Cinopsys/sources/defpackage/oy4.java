package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oy4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public oy4(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.e;
    }

    public final int e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oy4)) {
            return false;
        }
        oy4 oy4Var = (oy4) obj;
        return this.a == oy4Var.a && this.b == oy4Var.b && this.c == oy4Var.c && this.d == oy4Var.d && this.e == oy4Var.e && this.f == oy4Var.f;
    }

    public final int f() {
        return this.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ResponseCounts(addedCount=", ", existingCount=", ", updatedCount=");
        lra.B(sbS, this.c, ", deletedCount=", this.d, ", notFoundCount=");
        return cg5.p(sbS, this.e, ", processedCount=", this.f, ")");
    }
}
