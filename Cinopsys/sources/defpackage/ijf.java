package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ijf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public ijf(boolean z, int i, int i2, int i3, int i4) {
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
        if (!(obj instanceof ijf)) {
            return false;
        }
        ijf ijfVar = (ijf) obj;
        return this.a == ijfVar.a && this.b == ijfVar.b && this.c == ijfVar.c && this.d == ijfVar.d && this.e == ijfVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PushTotals(synced=", ", failed=", ", cleanedUp=");
        lra.B(sbS, this.c, ", pruned=", this.d, ", rateLimited=");
        return lra.r(sbS, this.e, ")");
    }

    public /* synthetic */ ijf(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }
}
