package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ikb {
    public static final zk4 a = new zk4(new ngb(10), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(fkb fkbVar, ut5 ut5Var, la3 la3Var) {
        gkb gkbVar;
        if (la3Var instanceof gkb) {
            gkbVar = (gkb) la3Var;
            int i = gkbVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                gkbVar.w = i - Integer.MIN_VALUE;
            } else {
                gkbVar = new gkb(la3Var);
            }
        } else {
            gkbVar = new gkb(la3Var);
        }
        Object obj = gkbVar.v;
        int i2 = gkbVar.w;
        if (i2 != 0) {
            if (i2 == 1) {
                throw lra.f(obj);
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        d26.N(obj);
        if (!((rr9) fkbVar).q.F) {
            ds.i("establishTextInputSession called from an unattached node");
            return;
        }
        t0b t0bVarT = rn3.T(fkbVar);
        scb scbVar = (scb) rn3.S(fkbVar).U;
        scbVar.getClass();
        if (e9e.z(scbVar, a) != null) {
            w46.o();
        } else {
            gkbVar.w = 1;
            b(t0bVarT, ut5Var, gkbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(t0b t0bVar, ut5 ut5Var, la3 la3Var) {
        hkb hkbVar;
        if (la3Var instanceof hkb) {
            hkbVar = (hkb) la3Var;
            int i = hkbVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                hkbVar.w = i - Integer.MIN_VALUE;
            } else {
                hkbVar = new hkb(la3Var);
            }
        } else {
            hkbVar = new hkb(la3Var);
        }
        Object obj = hkbVar.v;
        int i2 = hkbVar.w;
        if (i2 == 0) {
            d26.N(obj);
            hkbVar.w = 1;
            ((gt) t0bVar).M(ut5Var, hkbVar);
        } else {
            if (i2 == 1) {
                throw lra.f(obj);
            }
            if (i2 == 2) {
                throw lra.f(obj);
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
