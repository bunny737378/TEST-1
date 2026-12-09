package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class lw implements hc3 {
    public final View q;
    public final i4h t;
    public final hc3 u;
    public final AtomicReference v = new AtomicReference(null);

    public lw(View view, i4h i4hVar, hc3 hc3Var) {
        this.q = view;
        this.t = i4hVar;
        this.u = hc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(ekb ekbVar, la3 la3Var) {
        kw kwVar;
        if (la3Var instanceof kw) {
            kwVar = (kw) la3Var;
            int i = kwVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kwVar.x = i - Integer.MIN_VALUE;
            } else {
                kwVar = new kw(this, la3Var);
            }
        } else {
            kwVar = new kw(this, la3Var);
        }
        Object obj = kwVar.v;
        int i2 = kwVar.x;
        if (i2 == 0) {
            d26.N(obj);
            z zVar = new z(ekbVar, this, (byte) 13);
            ja3 ja3Var = null;
            a0 a0Var = new a0(this, ja3Var, (byte) 3);
            kwVar.x = 1;
            if (bv3.q(kwVar, new lg0((Object) zVar, (Object) this.v, (Object) a0Var, ja3Var, (byte) 16)) == jc3.q) {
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

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.u.i();
    }
}
