package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yof {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public yof(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yof)) {
            return false;
        }
        yof yofVar = (yof) obj;
        return this.a == yofVar.a && this.b == yofVar.b && this.c == yofVar.c && this.d == yofVar.d && this.e == yofVar.e && this.f == yofVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "Result(direct=", ", resolvedViaTvdb=", ", resolvedViaImdb=");
        lra.B(sbS, this.c, ", sentinelsWritten=", this.d, ", secondaryStamped=");
        return cg5.p(sbS, this.e, ", transient=", this.f, ")");
    }
}
