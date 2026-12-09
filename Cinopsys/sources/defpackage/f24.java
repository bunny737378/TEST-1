package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f24 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ byte y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f24(boolean z, gt5 gt5Var, sr9 sr9Var, boolean z2, zjg zjgVar, int i, int i2) {
        this.q = (byte) 3;
        this.v = z;
        this.t = gt5Var;
        this.u = sr9Var;
        this.w = z2;
        this.z = zjgVar;
        this.x = i;
        this.y = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.t;
        woi woiVar = woi.a;
        int i = this.x;
        Object obj4 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                byte b2 = this.y;
                sy1.p(iK, b2, (et5) obj4, (uu5) obj, this.u, (String) obj3, this.v, this.w);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                in4.b((String) obj3, this.u, this.v, this.w, (cz2) obj4, (uu5) obj, iK2, this.y);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                s6e.l(this.v, this.u, this.t, this.w, (cz2) obj4, (uu5) obj, iK3, this.y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                hoe.s(this.v, (gt5) obj3, this.u, this.w, (zjg) obj4, (uu5) obj, iK4, this.y);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f24(String str, sr9 sr9Var, boolean z, boolean z2, qt5 qt5Var, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = sr9Var;
        this.v = z;
        this.w = z2;
        this.z = qt5Var;
        this.x = i;
        this.y = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f24(boolean z, sr9 sr9Var, Object obj, boolean z2, cz2 cz2Var, int i, int i2) {
        this.q = (byte) 2;
        this.v = z;
        this.u = sr9Var;
        this.t = obj;
        this.w = z2;
        this.z = cz2Var;
        this.x = i;
        this.y = i2;
    }
}
