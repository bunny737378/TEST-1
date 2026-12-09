package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jqh implements qnb {
    public final int q;
    public final long t;

    public jqh(int i, long j) {
        this.q = i;
        this.t = j;
    }

    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        int i = (int) (j2 >> 32);
        int iE = ((w47Var.e() - i) / 2) + w47Var.a;
        long j3 = this.t;
        int iU = zsk.u(iE, 0, Math.max(0, ((int) (j3 >> 32)) - i));
        int i2 = (int) (j2 & 4294967295L);
        int i3 = w47Var.b - i2;
        int i4 = this.q;
        int i5 = i3 - i4;
        if (i5 < 0) {
            i5 = w47Var.d + i4;
        }
        return (((long) iU) << 32) | (((long) zsk.u(i5, 0, Math.max(0, ((int) (j3 & 4294967295L)) - i2))) & 4294967295L);
    }
}
