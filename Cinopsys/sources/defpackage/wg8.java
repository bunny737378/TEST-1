package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wg8 implements vg8 {
    public wh7 q;

    @Override // defpackage.vg8
    public final dh7 c(dh7 dh7Var) {
        rg8 rg8Var;
        rg8 rg8Var2 = dh7Var instanceof rg8 ? (rg8) dh7Var : null;
        if (rg8Var2 != null) {
            return rg8Var2;
        }
        dh7Var.getClass();
        gca gcaVar = (gca) dh7Var;
        qg8 qg8VarO1 = gcaVar.o1();
        return (qg8VarO1 == null || (rg8Var = qg8VarO1.P) == null) ? gcaVar : rg8Var;
    }

    @Override // defpackage.vg8
    public final dh7 d(kib kibVar) {
        wh7 wh7Var = this.q;
        wh7Var.getClass();
        return (dh7) wh7Var.b();
    }
}
