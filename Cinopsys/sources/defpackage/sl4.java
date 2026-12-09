package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sl4 extends rl4 {
    public final long[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public sl4(oj8 oj8Var) {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        super(jArr, jArr2, jArr4);
        this.d = jArr3;
        w1 w1Var = (w1) oj8Var.t;
        dok.k(jArr, (long[]) w1Var.u, (long[]) w1Var.t);
        dok.j(jArr2, (long[]) w1Var.u, (long[]) w1Var.t);
        System.arraycopy((long[]) w1Var.v, 0, jArr3, 0, 10);
        dok.e(jArr4, (long[]) oj8Var.u, tl4.b);
    }

    @Override // defpackage.rl4
    public final void a(long[] jArr, long[] jArr2) {
        dok.e(jArr, jArr2, this.d);
    }
}
