package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tv7 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ qt5 B;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ int x;
    public final /* synthetic */ byte y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tv7(ued uedVar, efd efdVar, sr9 sr9Var, gt5 gt5Var, boolean z, int i, int i2, int i3, int i4) {
        this.z = uedVar;
        this.A = efdVar;
        this.t = sr9Var;
        this.B = gt5Var;
        this.u = z;
        this.v = i;
        this.w = i2;
        this.x = i3;
        this.y = i4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        qt5 qt5Var = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                wj7.g((String) obj4, this.w, (et5) qt5Var, this.t, this.u, this.v, (String) obj3, (uu5) obj, iK, this.y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                sr9 sr9Var = this.t;
                boolean z = this.u;
                boolean z2 = this.v;
                int i2 = this.w;
                byte b2 = this.y;
                h7e.D((ued) obj4, (efd) obj3, sr9Var, (gt5) qt5Var, z, z2 ? 1 : 0, i2, (uu5) obj, iK2, b2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tv7(String str, int i, et5 et5Var, sr9 sr9Var, boolean z, boolean z2, String str2, int i2, int i3) {
        this.z = str;
        this.w = i;
        this.B = et5Var;
        this.t = sr9Var;
        this.u = z;
        this.v = z2;
        this.A = str2;
        this.x = i2;
        this.y = i3;
    }
}
