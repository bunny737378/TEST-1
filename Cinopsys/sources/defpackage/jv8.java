package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jv8 {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public jv8(int i, int i2, int i3) {
        boolean z = (i3 & 4) == 0;
        boolean z2 = (i3 & 8) == 0;
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    public final boolean a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv8)) {
            return false;
        }
        jv8 jv8Var = (jv8) obj;
        return this.a == jv8Var.a && this.b == jv8Var.b && this.c == jv8Var.c && this.d == jv8Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return lra.s(cg5.s(this.a, this.b, "OpResult(synced=", ", failed=", ", capRefused="), this.c, ", rateLimited=", this.d, ")");
    }
}
