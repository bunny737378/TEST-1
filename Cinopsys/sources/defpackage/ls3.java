package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ls3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vs3 t;

    public /* synthetic */ ls3(vs3 vs3Var, byte b) {
        this.q = b;
        this.t = vs3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        vs3 vs3Var = this.t;
        switch (b) {
            case 0:
                vv1 vv1Var = vs3Var.c;
                cd4 cd4Var = (cd4) obj;
                int i = cd4Var.a;
                Long lB = vs3Var.b();
                if (lB != null) {
                    zv1 zv1VarF = vv1Var.f(vv1Var.f(lB.longValue()).e);
                    if (vs3Var.a.b(zv1VarF.a)) {
                        vs3Var.e.setValue(zv1VarF);
                    }
                }
                vs3Var.g.setValue(cd4Var);
                break;
            case 1:
                Long l = (Long) obj;
                f4b f4bVar = vs3Var.f;
                if (l == null) {
                    f4bVar.setValue(null);
                } else {
                    dv1 dv1VarB = vs3Var.c.b(l.longValue());
                    f4bVar.setValue(vs3Var.a.b(dv1VarB.q) ? dv1VarB : null);
                }
                break;
            default:
                zv1 zv1VarF2 = vs3Var.c.f(((Long) obj).longValue());
                if (vs3Var.a.b(zv1VarF2.a)) {
                    vs3Var.e.setValue(zv1VarF2);
                }
                break;
        }
        return woiVar;
    }
}
