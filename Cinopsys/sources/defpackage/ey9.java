package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ey9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ey9(l1f l1fVar, kv6 kv6Var, boolean z, boolean z2, sr9 sr9Var, boolean z3, int i) {
        this.q = (byte) 1;
        this.y = l1fVar;
        this.z = kv6Var;
        this.t = z;
        this.u = z2;
        this.v = sr9Var;
        this.w = z3;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        Object obj3 = this.v;
        Object obj4 = this.z;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                xg7.E((nv9) obj5, this.t, this.u, this.w, (wt5) obj4, (sr9) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                f4c.h((l1f) obj5, (kv6) obj4, this.t, this.u, (sr9) obj3, this.w, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                syd.z((wv0) obj5, this.t, this.u, this.w, (tx4) obj4, (gt5) obj3, (uu5) obj, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                c6e.G((cte) obj5, this.t, this.u, this.w, (wt5) obj4, (sr9) obj3, (uu5) obj, iK4);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ey9(Object obj, boolean z, boolean z2, boolean z3, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.y = obj;
        this.t = z;
        this.u = z2;
        this.w = z3;
        this.z = obj2;
        this.v = obj3;
        this.x = i;
    }
}
