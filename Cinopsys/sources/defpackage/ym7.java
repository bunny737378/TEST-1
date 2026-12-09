package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ym7 {
    public final gt5 a;
    public bc4 c;
    public int f;
    public final ai2 b = new ai2((byte) 28);
    public int d = -1;
    public int e = -1;

    public ym7(gt5 gt5Var) {
        this.a = gt5Var;
    }

    public final xm7 a(int i, long j, boolean z, gt5 gt5Var) {
        bc4 bc4Var = this.c;
        if (bc4Var == null) {
            return tk4.a;
        }
        cqb cqbVar = (cqb) bc4Var.d;
        boolean z2 = cqbVar instanceof zw;
        bqb bqbVar = new bqb(bc4Var, i, j, this.b, gt5Var);
        if (!z2) {
            cqbVar.a(bqbVar);
        } else if (z) {
            zw zwVar = (zw) cqbVar;
            zwVar.t.add(new nrb(1, bqbVar));
            if (!zwVar.u) {
                zwVar.u = true;
                zwVar.q.post(zwVar);
            }
        } else {
            zw zwVar2 = (zw) cqbVar;
            zwVar2.t.add(new nrb(0, bqbVar));
            if (!zwVar2.u) {
                zwVar2.u = true;
                zwVar2.q.post(zwVar2);
            }
        }
        ry.w("compose:lazy:schedule_prefetch:index", i);
        return bqbVar;
    }
}
