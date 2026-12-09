package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gh7 {
    public final int a;
    public final int b;
    public final boolean c;

    public gh7(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh7)) {
            return false;
        }
        gh7 gh7Var = (gh7) obj;
        return this.a == gh7Var.a && this.b == gh7Var.b && this.c == gh7Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return lra.r(cg5.s(this.a, this.b, "BidiRun(start=", ", end=", ", isRtl="), this.c, ")");
    }
}
