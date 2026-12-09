package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uqd implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xqd t;

    public /* synthetic */ uqd(xqd xqdVar, byte b) {
        this.q = b;
        this.t = xqdVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        xqd xqdVar = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf(xqdVar.F);
            default:
                lk5 lk5Var = xqdVar.l0;
                if (!lk5Var.q.F) {
                    return null;
                }
                gk5 gk5VarY1 = lk5Var.y1();
                int iOrdinal = gk5VarY1.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return null;
                    }
                    qp3.c();
                    return null;
                }
                if (gk5VarY1.a()) {
                    return lk5Var.w1(null);
                }
                lk5 lk5VarG = ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).g();
                if (lk5VarG != null) {
                    return lk5VarG.w1(rn3.R(lk5Var));
                }
                return null;
        }
    }
}
