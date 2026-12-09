package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class stj {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public /* synthetic */ stj(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) == 0, (i3 & 8) == 0);
    }

    public final boolean a() {
        return this.d;
    }

    public final int b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof stj)) {
            return false;
        }
        stj stjVar = (stj) obj;
        return this.a == stjVar.a && this.b == stjVar.b && this.c == stjVar.c && this.d == stjVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return lra.s(cg5.s(this.a, this.b, "WetrakrOpResult(synced=", ", failed=", ", rateLimited="), this.c, ", capRefused=", this.d, ")");
    }

    public stj(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }
}
