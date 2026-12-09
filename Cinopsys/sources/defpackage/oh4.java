package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oh4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ph4 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ oh4(ph4 ph4Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = ph4Var;
        this.u = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ai2 ai2VarE0;
        byte b = this.q;
        gt5 gt5Var = this.u;
        ph4 ph4Var = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var2 = (ph4) obj;
                w04 w04VarB = ph4Var2.E0().b();
                eh7 eh7VarJ = ph4Var2.E0().J();
                my1 my1VarH = ph4Var2.E0().H();
                long jO = ph4Var2.E0().O();
                j56 j56Var = (j56) ph4Var2.E0().u;
                w04 w04VarB2 = ph4Var.E0().b();
                eh7 eh7VarJ2 = ph4Var.E0().J();
                my1 my1VarH2 = ph4Var.E0().H();
                long jO2 = ph4Var.E0().O();
                j56 j56Var2 = (j56) ph4Var.E0().u;
                ai2 ai2VarE1 = ph4Var.E0();
                ai2VarE1.h0(w04VarB);
                ai2VarE1.i0(eh7VarJ);
                ai2VarE1.g0(my1VarH);
                ai2VarE1.j0(jO);
                ai2VarE1.u = j56Var;
                my1VarH.j();
                try {
                    gt5Var.j(ph4Var);
                    return woi.a;
                } finally {
                    my1VarH.q();
                    ai2VarE0 = ph4Var.E0();
                    ai2VarE0.h0(w04VarB2);
                    ai2VarE0.i0(eh7VarJ2);
                    ai2VarE0.g0(my1VarH2);
                    ai2VarE0.j0(jO2);
                    ai2VarE0.u = j56Var2;
                }
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                float fY0 = ph4Var.y0(((cf4) gt5Var.j(num)).q + 26.0f + 0.0f);
                float fY1 = ph4Var.y0(202.0f);
                return new rma((((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L));
            default:
                Integer num2 = (Integer) obj;
                num2.getClass();
                float fY2 = ph4Var.y0(((cf4) gt5Var.j(num2)).q + 26.0f + 0.0f);
                float fY3 = ph4Var.y0(202.0f);
                return new rma((((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(fY3)) & 4294967295L));
        }
    }
}
