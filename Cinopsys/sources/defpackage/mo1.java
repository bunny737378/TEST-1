package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mo1 extends rr9 implements eo1, zg7 {
    public g73 G;
    public boolean H;

    public static final b1d t1(mo1 mo1Var, gca gcaVar, e5 e5Var) {
        b1d b1dVar;
        if (mo1Var.F && mo1Var.H) {
            gca gcaVarR = rn3.R(mo1Var);
            if (!gcaVar.q1().F) {
                gcaVar = null;
            }
            if (gcaVar != null && (b1dVar = (b1d) e5Var.b()) != null) {
                return dbg.y(gcaVarR, gcaVar, b1dVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.eo1
    public final Object f0(gca gcaVar, e5 e5Var, la3 la3Var) {
        ko1 ko1Var;
        if (la3Var instanceof ko1) {
            ko1Var = (ko1) la3Var;
            int i = ko1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ko1Var.x = i - Integer.MIN_VALUE;
            } else {
                ko1Var = new ko1(this, la3Var);
            }
        } else {
            ko1Var = new ko1(this, la3Var);
        }
        Object obj = ko1Var.v;
        int i2 = ko1Var.x;
        if (i2 == 0) {
            d26.N(obj);
            gc1 gc1Var = new gc1((Object) this, (Object) gcaVar, (Object) e5Var, (Object) new u01((Object) this, (Object) gcaVar, (Object) e5Var, (byte) 4), (ja3) null, (byte) 1);
            ko1Var.x = 1;
            Object objQ = bv3.q(ko1Var, gc1Var);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.zg7
    public final void u(dh7 dh7Var) {
        this.H = true;
    }
}
