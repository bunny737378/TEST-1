package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zn1 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zn1(sr9 sr9Var, rg1 rg1Var, cz2 cz2Var, int i, int i2) {
        this.t = sr9Var;
        this.x = rg1Var;
        this.u = cz2Var;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                qt.a(this.t, (rg1) obj3, this.u, (uu5) obj, iK, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                rn3.m((cyf) obj3, this.t, this.u, (uu5) obj, iK2, this.w);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zn1(cyf cyfVar, sr9 sr9Var, cz2 cz2Var, int i, int i2) {
        this.x = cyfVar;
        this.t = sr9Var;
        this.u = cz2Var;
        this.v = i;
        this.w = i2;
    }
}
