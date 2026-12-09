package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z67 extends rr9 implements qh7 {
    public int D0(og8 og8Var, sa9 sa9Var, int i) {
        return sa9Var.e0(i);
    }

    public int O0(og8 og8Var, sa9 sa9Var, int i) {
        return sa9Var.u(i);
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        long jT1 = t1(sa9Var, j);
        if (u1()) {
            jT1 = h63.e(j, jT1);
        }
        lib libVarI = sa9Var.I(jT1);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 9));
    }

    public int k(og8 og8Var, sa9 sa9Var, int i) {
        return sa9Var.D(i);
    }

    public int s0(og8 og8Var, sa9 sa9Var, int i) {
        return sa9Var.d(i);
    }

    public abstract long t1(sa9 sa9Var, long j);

    public abstract boolean u1();
}
