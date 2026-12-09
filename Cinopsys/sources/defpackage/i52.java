package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i52 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ do7 t;

    public /* synthetic */ i52(do7 do7Var, byte b) {
        this.q = b;
        this.t = do7Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        do7 do7Var = this.t;
        switch (b) {
            case 0:
                return new s7g(do7Var, true, mp4.q);
            case 1:
                return Boolean.valueOf(do7Var.i.a());
            case 2:
                return Integer.valueOf(((c4b) do7Var.d.b).h());
            case 3:
                if (((c4b) do7Var.d.b).h() > 0 || ((c4b) do7Var.d.c).h() > 50) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                float f = c44.b;
                return Float.valueOf(((c4b) do7Var.d.b).h() == 0 ? ((c4b) do7Var.d.c).h() : Float.POSITIVE_INFINITY);
            case 5:
                return Integer.valueOf(do7Var.h().q);
            case 6:
                return Integer.valueOf(((wn7) do7Var.e.getValue()).k);
            case 7:
                wn7 wn7VarH = do7Var.h();
                xn7 xn7Var = (xn7) ql2.T0(wn7VarH.n);
                return new k3b(Integer.valueOf(xn7Var != null ? xn7Var.a : -1), Integer.valueOf(wn7VarH.q));
            case 8:
                if (((c4b) do7Var.d.b).h() == 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                zn7 zn7Var = do7Var.d;
                if (((c4b) zn7Var.b).h() > 0 || ((c4b) zn7Var.c).h() > 50) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                return Integer.valueOf((((c4b) do7Var.d.b).h() / 3) * 3);
            default:
                int iH = ((c4b) do7Var.d.b).h();
                int iH2 = ((c4b) do7Var.d.c).h();
                if (iH > 0 || iH2 > 50) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
