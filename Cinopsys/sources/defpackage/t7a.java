package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t7a implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ int u;

    public /* synthetic */ t7a(float f, int i, byte b) {
        this.q = b;
        this.t = f;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        float f = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).intValue();
        int i2 = i | 1;
        switch (b) {
            case 0:
                uh7.b(f, nal.K(i2), uu5Var);
                break;
            case 1:
                o7g.I(f, nal.K(i2), uu5Var);
                break;
            default:
                a7e.E(f, nal.K(i2), uu5Var);
                break;
        }
        return woiVar;
    }
}
