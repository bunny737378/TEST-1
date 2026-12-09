package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yo2 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ short v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yo2(euh euhVar, et5 et5Var, sr9 sr9Var, float f, int i, int i2) {
        this.x = euhVar;
        this.y = et5Var;
        this.u = sr9Var;
        this.t = f;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.v;
        qt5 qt5Var = this.y;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                hz1.v((euh) obj3, (et5) qt5Var, this.u, this.t, (uu5) obj, iK, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                up4.a((String) obj3, this.t, this.u, (cz2) qt5Var, (uu5) obj, iK2, this.w);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yo2(String str, float f, sr9 sr9Var, cz2 cz2Var, int i, int i2) {
        this.x = str;
        this.t = f;
        this.u = sr9Var;
        this.y = cz2Var;
        this.v = i;
        this.w = i2;
    }
}
