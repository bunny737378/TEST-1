package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jff {
    public final int a;
    public final int b;
    public final int c;

    public jff(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jff)) {
            return false;
        }
        jff jffVar = (jff) obj;
        return this.a == jffVar.a && this.b == jffVar.b && this.c == jffVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "RefreshCounts(refreshed=", ", skipped=", ", failed="), this.c, ")");
    }
}
