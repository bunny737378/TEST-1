package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class axi extends h3b {
    public final f4b A;
    public float B;
    public dm2 C;
    public final f4b x = tl8.B(new ysf(0));
    public final f4b y = tl8.B(Boolean.FALSE);
    public final vwi z;

    public axi(a66 a66Var, bxi bxiVar) {
        vwi vwiVar = new vwi(a66Var, bxiVar);
        vwiVar.j = new qie(this, (byte) 12);
        this.z = vwiVar;
        this.A = new f4b(woi.a, pp6.H);
        this.B = 1.0f;
    }

    @Override // defpackage.h3b
    public final boolean b(float f) {
        this.B = f;
        return true;
    }

    @Override // defpackage.h3b
    public final boolean c(dm2 dm2Var) {
        this.C = dm2Var;
        return true;
    }

    @Override // defpackage.h3b
    public final long h() {
        return ((ysf) this.x.getValue()).a;
    }

    @Override // defpackage.h3b
    public final void i(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        dm2 dm2Var = this.C;
        vwi vwiVar = this.z;
        if (dm2Var == null) {
            dm2Var = (dm2) vwiVar.k.getValue();
        }
        if (((Boolean) this.y.getValue()).booleanValue() && ei7Var.getLayoutDirection() == eh7.t) {
            long jQ0 = oy1Var.Q0();
            ai2 ai2Var = oy1Var.t;
            long jO = ai2Var.O();
            ai2Var.H().j();
            try {
                ((p26) ai2Var.t).A(-1.0f, 1.0f, jQ0);
                vwiVar.e(ei7Var, this.B, dm2Var);
                lra.v(ai2Var, jO);
            } catch (Throwable th) {
                lra.v(ai2Var, jO);
                throw th;
            }
        } else {
            vwiVar.e(ei7Var, this.B, dm2Var);
        }
        this.A.getValue();
    }
}
