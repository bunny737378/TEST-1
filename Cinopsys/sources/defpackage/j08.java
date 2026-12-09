package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j08 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pz7 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ int w;

    public /* synthetic */ j08(pz7 pz7Var, boolean z, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = pz7Var;
        this.u = z;
        this.v = sr9Var;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        sr9 sr9Var = this.v;
        boolean z = this.u;
        pz7 pz7Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                a18.z(pz7Var, z, sr9Var, uu5Var, nal.K(i2));
                break;
            default:
                a18.y(pz7Var, z, sr9Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
