package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fv2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s3h t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ cz2 v;
    public final /* synthetic */ int w;

    public /* synthetic */ fv2(s3h s3hVar, boolean z, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = s3hVar;
        this.u = z;
        this.v = cz2Var;
        this.w = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        cz2 cz2Var = this.v;
        boolean z = this.u;
        s3h s3hVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                hz1.k(s3hVar, z, cz2Var, uu5Var, nal.K(i2));
                break;
            default:
                cz1.x(s3hVar, z, cz2Var, uu5Var, nal.K(i2));
                break;
        }
        return woiVar;
    }
}
