package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xw8 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public xw8(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    public final int a() {
        return this.c;
    }

    public final boolean b() {
        return this.d;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw8)) {
            return false;
        }
        xw8 xw8Var = (xw8) obj;
        return this.a == xw8Var.a && this.b == xw8Var.b && this.c == xw8Var.c && this.d == xw8Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "RefreshCounts(refreshed=", ", skipped=", ", failed=");
        sbS.append(this.c);
        sbS.append(", needsRetry=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ xw8() {
        this(0, 0, 0, false);
    }
}
