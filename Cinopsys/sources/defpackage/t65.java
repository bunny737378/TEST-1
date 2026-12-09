package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t65 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t65(sr9 sr9Var, float f, int i, int i2, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = f;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.w;
        byte b3 = this.v;
        float f = this.u;
        sr9 sr9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i = b3 | 1;
        switch (b) {
            case 0:
                cs4.f(sr9Var, f, uu5Var, nal.K(i), b2);
                break;
            default:
                vbb.P(sr9Var, f, uu5Var, nal.K(i), b2);
                break;
        }
        return woiVar;
    }
}
