package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tca {
    public final nrd a;
    public final ut5 b;
    public w04 c;
    public boolean d;
    public final oj8 e = new oj8((byte) 9);

    public tca(nrd nrdVar, ut5 ut5Var, w04 w04Var) {
        this.a = nrdVar;
        this.b = ut5Var;
        this.c = w04Var;
    }

    public boolean a(bmb bmbVar) {
        return bmbVar.f == 6;
    }

    public final void b(bmb bmbVar, cmb cmbVar, long j) {
        List list = bmbVar.a;
        List list2 = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((jmb) list.get(i)).q()) {
                return;
            }
        }
        if (a(bmbVar)) {
            if (cmbVar == cmb.q && this.d) {
                c(bmbVar);
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((jmb) list2.get(i2)).a();
                }
            }
            if (cmbVar == cmb.t && !this.d && c(bmbVar)) {
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((jmb) list2.get(i3)).a();
                }
            }
        }
    }

    public abstract boolean c(bmb bmbVar);

    public final void d(w04 w04Var) {
        this.c = w04Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ut5 ut5Var, la3 la3Var) {
        sca scaVar;
        if (la3Var instanceof sca) {
            scaVar = (sca) la3Var;
            int i = scaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                scaVar.x = i - Integer.MIN_VALUE;
            } else {
                scaVar = new sca(this, la3Var);
            }
        } else {
            scaVar = new sca(this, la3Var);
        }
        Object obj = scaVar.v;
        int i2 = scaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            this.d = true;
            nq6 nq6Var = new nq6((byte) 20, ja3Var, (Object) this, (Object) ut5Var);
            scaVar.x = 1;
            yb3 yb3Var = scaVar.t;
            yb3Var.getClass();
            tfg tfgVar = new tfg(scaVar, yb3Var);
            Object objF0 = jn4.f0(tfgVar, true, tfgVar, nq6Var);
            jc3 jc3Var = jc3.q;
            if (objF0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        this.d = false;
        return woi.a;
    }
}
