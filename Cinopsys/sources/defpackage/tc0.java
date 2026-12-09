package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class tc0 implements wb3 {
    public final /* synthetic */ AtomicReference q;
    public final /* synthetic */ vsb t;

    public tc0(AtomicReference atomicReference, vsb vsbVar) {
        this.q = atomicReference;
        this.t = vsbVar;
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(cz2 cz2Var, la3 la3Var) {
        sc0 sc0Var;
        if (la3Var instanceof sc0) {
            sc0Var = (sc0) la3Var;
            int i = sc0Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sc0Var.x = i - Integer.MIN_VALUE;
            } else {
                sc0Var = new sc0(this, la3Var);
            }
        } else {
            sc0Var = new sc0(this, la3Var);
        }
        Object obj = sc0Var.v;
        int i2 = sc0Var.x;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            sc0Var.x = 1;
            fy1 fy1Var = new fy1(1, ayc.J(sc0Var));
            fy1Var.w();
            vsb vsbVar = this.t;
            fy1Var.y(new uw(vsbVar, b));
            ey1 ey1Var = (ey1) this.q.getAndSet(fy1Var);
            if (ey1Var != null) {
                ey1Var.a(null);
            }
            vsbVar.j(cz2Var);
            if (fy1Var.t() == jc3.q) {
                return;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            d26.N(obj);
        }
        qp3.j();
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return g.D;
    }
}
