package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y52 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ c30 t;
    public final /* synthetic */ long u;

    public /* synthetic */ y52(long j, c30 c30Var) {
        this.u = j;
        this.t = c30Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        c30 c30Var = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                ph4.X0(ph4Var, wl2.c(1.0f - (Math.abs((float) Math.sin((((Number) c30Var.t.getValue()).floatValue() * 3.0f) * 3.1415927f)) * 0.6f), this.u), 0.0f, 0L, 0.0f, null, 0, 126);
                break;
            default:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fCos = (((1.0f - ((float) Math.cos(((((Number) c30Var.t.getValue()).floatValue() * 2.0f) * 2.0f) * 3.1415927f))) * 0.15f) / 2.0f) + 1.0f;
                float fY0 = ph4Var2.y0(1.5f);
                fw fwVarX = u6e.x(new float[]{8.0f, 8.0f});
                float fB = (ysf.b(ph4Var2.i()) / 2.0f) * fCos;
                gdg gdgVar = new gdg(fY0, 0.0f, 0, 0, fwVarX, 14);
                long j = this.u;
                ph4.X0(ph4Var2, j, fB, 0L, 0.0f, gdgVar, 0, 108);
                ph4.X0(ph4Var2, wl2.c(0.5f, j), (ysf.b(ph4Var2.i()) / 2.8f) * fCos, 0L, 0.0f, new gdg(fY0, 0.0f, 0, 0, fwVarX, 14), 0, 108);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ y52(c30 c30Var, long j) {
        this.t = c30Var;
        this.u = j;
    }
}
