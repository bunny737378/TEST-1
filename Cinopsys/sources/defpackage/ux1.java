package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ux1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ int w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ux1(String str, et5 et5Var, et5 et5Var2, boolean z, sr9 sr9Var, int i, int i2) {
        this.q = (byte) 2;
        this.y = str;
        this.t = et5Var;
        this.u = et5Var2;
        this.v = z;
        this.z = sr9Var;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                k2g.l((String) obj4, this.t, this.u, (String) obj3, this.v, (uu5) obj, iK, this.x);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                as4.h((rl5) obj4, this.t, this.u, (sr9) obj3, this.v, (uu5) obj, iK2, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                n7b.c((String) obj4, this.t, this.u, this.v, (sr9) obj3, (uu5) obj, iK3, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ux1(Object obj, et5 et5Var, et5 et5Var2, Object obj2, boolean z, int i, int i2, byte b) {
        this.q = b;
        this.y = obj;
        this.t = et5Var;
        this.u = et5Var2;
        this.z = obj2;
        this.v = z;
        this.w = i;
        this.x = i2;
    }
}
