package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c50 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ sr9 y;

    public /* synthetic */ c50(int i, int i2, et5 et5Var, sr9 sr9Var, String str, boolean z) {
        this.t = str;
        this.x = et5Var;
        this.w = z;
        this.y = sr9Var;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.v;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                String str = (String) obj3;
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                u6e.m(this.u, iK, this.x, (uu5) obj, this.y, str, this.w);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                vbb.b((String) obj3, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                qw4.e(this.u, (gvc) obj3, this.w, this.y, this.x, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ c50(int i, gvc gvcVar, boolean z, sr9 sr9Var, et5 et5Var, int i2) {
        this.u = i;
        this.t = gvcVar;
        this.w = z;
        this.y = sr9Var;
        this.x = et5Var;
        this.v = i2;
    }

    public /* synthetic */ c50(String str, int i, int i2, boolean z, et5 et5Var, sr9 sr9Var, int i3) {
        this.t = str;
        this.u = i;
        this.v = i2;
        this.w = z;
        this.x = et5Var;
        this.y = sr9Var;
    }
}
