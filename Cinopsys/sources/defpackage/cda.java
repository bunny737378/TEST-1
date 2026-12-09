package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cda implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ short v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cda(int i, int i2, et5 et5Var, String str, boolean z) {
        this.x = str;
        this.u = et5Var;
        this.t = z;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.v;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                byte b2 = this.w;
                et5 et5Var = this.u;
                xg7.Q(iK, b2, et5Var, (uu5) obj, (String) obj3, this.t);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                byte b3 = this.w;
                et5 et5Var2 = this.u;
                a7e.f(iK2, b3, et5Var2, (uu5) obj, (sr9) obj3, this.t);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cda(boolean z, et5 et5Var, sr9 sr9Var, int i, int i2) {
        this.t = z;
        this.u = et5Var;
        this.x = sr9Var;
        this.v = i;
        this.w = i2;
    }
}
