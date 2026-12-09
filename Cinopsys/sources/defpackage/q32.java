package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q32 {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    public q32(boolean z, int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q32)) {
            return false;
        }
        q32 q32Var = (q32) obj;
        return this.a == q32Var.a && this.b == q32Var.b && this.c == q32Var.c && this.d == q32Var.d && this.e == q32Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        boolean z = this.e;
        StringBuilder sbS = cg5.s(i, i2, "Change(preStart=", ", preEnd=", ", originalStart=");
        lra.B(sbS, i3, ", originalEnd=", i4, ", isFromHardwareSource=");
        return lra.r(sbS, z, ")");
    }
}
