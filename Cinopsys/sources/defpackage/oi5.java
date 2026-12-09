package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oi5 {
    public final int a;
    public final ti5 b;
    public final long c;
    public final int d;
    public final int e;

    public oi5(int i, ti5 ti5Var, long j, int i2, int i3) {
        this.a = i;
        this.b = ti5Var;
        this.c = j;
        this.d = i2;
        this.e = i3;
    }

    public final lt4 a(ni5 ni5Var, boolean z, int i, int i2, int i3, int i4) {
        if (!ni5Var.b) {
            return null;
        }
        this.b.getClass();
        return null;
    }

    public final ni5 b(boolean z, int i, long j, k47 k47Var, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = i3 + i4;
        if (k47Var == null) {
            return new ni5(true, true);
        }
        long j2 = k47Var.a;
        this.b.getClass();
        if (i2 >= Integer.MAX_VALUE || ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)) < 0) {
            return new ni5(true, true);
        }
        if (i == 0 || (i < this.a && ((int) (j >> 32)) - ((int) (j2 >> 32)) >= 0)) {
            return new ni5(false, false);
        }
        return z2 ? new ni5(true, true) : new ni5(true, b(z, 0, k47.a(g63.h(this.c), (((int) (j & 4294967295L)) - this.e) - i4), new k47(k47.a(((int) (j2 >> 32)) - this.d, (int) (j2 & 4294967295L))), i2 + 1, i5, 0, true, false).b);
    }
}
