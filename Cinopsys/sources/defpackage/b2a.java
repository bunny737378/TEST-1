package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class b2a extends znk {
    public final y3a t;
    public final ArrayList u;
    public final y3a v;
    public final bh w;

    public b2a() {
        super((byte) 3);
        this.t = d26.n();
        this.u = new ArrayList();
        this.v = new y3a();
        om5 om5Var = new om5(this, (byte) 10);
        xyf.b(xyf.a);
        synchronized (xyf.d) {
            xyf.i = ql2.g1(xyf.i, om5Var);
        }
        this.w = new bh(om5Var, (byte) 9);
    }

    public final void a0(u8e u8eVar, Object obj) {
        this.u.add(new y1a(obj, (s32) u8eVar));
    }

    @Override // defpackage.znk
    public final void j(s32 s32Var) {
        this.u.add(new z1a(s32Var));
    }

    @Override // defpackage.znk
    public final void k() {
        synchronized (this.q) {
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                a2a a2aVar = (a2a) arrayList.get(i);
                if (a2aVar instanceof y1a) {
                    d26.e(this.t, ((y1a) a2aVar).a, ((y1a) a2aVar).b);
                } else {
                    if (!(a2aVar instanceof z1a)) {
                        throw new wv2();
                    }
                    d26.I(this.t, ((z1a) a2aVar).a);
                }
            }
        }
        this.u.clear();
    }

    @Override // defpackage.znk
    public final void l() {
        this.w.d();
        this.u.clear();
        this.v.a();
        synchronized (this.q) {
            this.t.a();
        }
    }

    @Override // defpackage.znk
    public final gt5 u(s32 s32Var) {
        y3a y3aVar = this.v;
        gt5 fu6Var = (gt5) y3aVar.g(s32Var);
        if (fu6Var == null) {
            fu6Var = new fu6((Object) this, (Object) s32Var, (byte) 21);
            int iF = y3aVar.f(s32Var);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = y3aVar.c;
            Object obj = objArr[iF];
            y3aVar.b[iF] = s32Var;
            objArr[iF] = fu6Var;
        }
        return fu6Var;
    }

    @Override // defpackage.znk
    public final void v(s32 s32Var) {
        this.v.k(s32Var);
        j(s32Var);
        k();
    }
}
