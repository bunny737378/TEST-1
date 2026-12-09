package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j9c implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ float u;
    public final /* synthetic */ Object v;

    public /* synthetic */ j9c(float f, int i, et5 et5Var) {
        this.t = i;
        this.v = et5Var;
        this.u = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.u;
        Object obj2 = this.v;
        int i = this.t;
        switch (b) {
            case 0:
                ti2 ti2Var = (ti2) obj2;
                j8e.q((l8e) obj, new a3c(((Number) zsk.y(Float.valueOf(f), ti2Var)).floatValue(), ti2Var, i));
                break;
            default:
                et5 et5Var = (et5) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                if (i == 2) {
                    xcdVar.m(nl4.e.b(jlg.n(((Number) et5Var.b()).floatValue(), f + 0.01f, 0.15f)) * 360.0f);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ j9c(float f, ti2 ti2Var, int i) {
        this.u = f;
        this.v = ti2Var;
        this.t = i;
    }
}
