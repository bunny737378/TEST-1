package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x95 {
    public final t95 a;
    public final boolean b;
    public int d;
    public long c = Long.MIN_VALUE;
    public long e = 0;

    public x95(t95 t95Var, boolean z) {
        this.a = t95Var;
        this.b = z;
    }

    public final void a(boolean z) {
        long jC;
        t95 t95Var = this.a;
        if (z && this.b && t95Var != null && bs.j()) {
            gu3 gu3Var = gu3.a;
            jC = gu3.C();
        } else {
            jC = Long.MIN_VALUE;
        }
        this.c = jC;
        this.d = t95Var != null ? t95Var.d : 0;
    }
}
