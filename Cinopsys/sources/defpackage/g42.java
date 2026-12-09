package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class g42 extends u32 {
    public final Iterable v;

    public /* synthetic */ g42(Iterable iterable) {
        this(iterable, ip4.q, -2, hp1.q);
    }

    @Override // defpackage.u32
    public final Object e(vsb vsbVar, ja3 ja3Var) {
        x8e x8eVar = new x8e(vsbVar);
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            i53.A(vsbVar, null, null, new a0((byte) 19, (ja3) null, it.next(), (Object) x8eVar), 3);
        }
        return woi.a;
    }

    @Override // defpackage.u32
    public final u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new g42(this.v, yb3Var, i, hp1Var);
    }

    @Override // defpackage.u32
    public final s32 h(hc3 hc3Var) {
        ut5 vtVar = new vt(this, null, (byte) 2);
        vsb vsbVar = new vsb(bf3.R(hc3Var, this.q), rn3.d(this.t, 4, hp1.q));
        vsbVar.u0(lc3.q, vsbVar, vtVar);
        return vsbVar;
    }

    public g42(Iterable iterable, yb3 yb3Var, int i, hp1 hp1Var) {
        super(yb3Var, i, hp1Var);
        this.v = iterable;
    }
}
