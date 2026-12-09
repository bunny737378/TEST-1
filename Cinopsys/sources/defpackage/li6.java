package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ tj6 t;
    public final /* synthetic */ rk6 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ li6(rk6 rk6Var, tj6 tj6Var, e4a e4aVar) {
        this.q = (byte) 2;
        this.u = rk6Var;
        this.t = tj6Var;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qg6 qg6Var = qg6.a;
        tg6 tg6Var = tg6.a;
        jg6 jg6Var = jg6.a;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        rk6 rk6Var = this.u;
        tj6 tj6Var = this.t;
        switch (b) {
            case 0:
                int iOrdinal = tj6Var.ordinal();
                if (iOrdinal == 0) {
                    rk6Var.C(qg6Var);
                    e4aVar.setValue(rm1.q);
                } else if (iOrdinal == 1) {
                    rk6Var.C(tg6Var);
                    e4aVar.setValue(rm1.t);
                } else if (iOrdinal == 2) {
                    rk6Var.C(jg6Var);
                    e4aVar.setValue(rm1.u);
                } else if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                return woiVar;
            case 1:
                int iOrdinal2 = tj6Var.ordinal();
                if (iOrdinal2 == 0) {
                    rk6Var.C(qg6Var);
                    e4aVar.setValue(rm1.y);
                } else if (iOrdinal2 == 1) {
                    rk6Var.C(tg6Var);
                    e4aVar.setValue(rm1.z);
                } else if (iOrdinal2 == 2) {
                    rk6Var.C(jg6Var);
                    e4aVar.setValue(rm1.A);
                } else if (iOrdinal2 != 3) {
                    qp3.c();
                    return null;
                }
                return woiVar;
            case 2:
                rk6Var.C(tj6Var == tj6.u ? kg6.a : sg6.a);
                e4aVar.setValue(rm1.B);
                return woiVar;
            default:
                int iOrdinal3 = tj6Var.ordinal();
                if (iOrdinal3 == 0) {
                    e4aVar.setValue(rm1.D);
                } else if (iOrdinal3 == 1) {
                    e4aVar.setValue(rm1.E);
                } else if (iOrdinal3 != 2 && iOrdinal3 != 3) {
                    qp3.c();
                    return null;
                }
                rk6Var.C(vg6.a);
                return woiVar;
        }
    }

    public /* synthetic */ li6(tj6 tj6Var, rk6 rk6Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = tj6Var;
        this.u = rk6Var;
        this.v = e4aVar;
    }
}
