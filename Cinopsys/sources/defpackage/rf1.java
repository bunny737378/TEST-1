package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rf1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ rf1(jw6 jw6Var, String str, int i, boolean z, gt5 gt5Var, sr9 sr9Var, int i2) {
        this.q = (byte) 5;
        this.v = jw6Var;
        this.w = str;
        this.u = i;
        this.t = z;
        this.y = gt5Var;
        this.x = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                u6e.w(this.t, (lqh) obj5, (e4a) obj4, (sr9) obj6, (cz2) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                zr4.d((Integer) obj5, (Double) obj4, (String) obj6, (wv0) obj3, this.t, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                gk7.a((qx3) obj5, (yz) obj4, (c4b) obj6, (do7) obj3, this.t, (uu5) obj, iK3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                q7b.m((String) obj5, (src) obj4, this.t, (String) obj3, (sr9) obj6, (uu5) obj, iK4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iK5 = nal.K(1);
                dbb.g((cyb) obj5, this.u, this.t, (gt5) obj4, (sr9) obj6, (sr9) obj3, (uu5) obj, iK5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iK6 = nal.K(1);
                vbb.V((jw6) obj5, (String) obj4, this.u, this.t, (gt5) obj3, (sr9) obj6, (uu5) obj, iK6);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iK7 = nal.K(i | 1);
                oah.m(this.t, (et5) obj5, (u9h) obj4, (jhd) obj6, (cz2) obj3, (uu5) obj, iK7);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK8 = nal.K(196609);
                oah.l((sr9) obj6, this.u, (go) obj5, this.t ? 1 : 0, (u9h) obj4, (et5) obj3, (uu5) obj, iK8);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ rf1(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.y = obj4;
        this.t = z;
        this.u = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rf1(sr9 sr9Var, int i, go goVar, int i2, u9h u9hVar, et5 et5Var, int i3) {
        this.q = (byte) 7;
        this.x = sr9Var;
        this.u = i;
        this.v = goVar;
        this.t = i2;
        this.w = u9hVar;
        this.y = et5Var;
    }

    public /* synthetic */ rf1(cyb cybVar, int i, boolean z, gt5 gt5Var, sr9 sr9Var, sr9 sr9Var2, int i2) {
        this.q = (byte) 4;
        this.v = cybVar;
        this.u = i;
        this.t = z;
        this.w = gt5Var;
        this.x = sr9Var;
        this.y = sr9Var2;
    }

    public /* synthetic */ rf1(String str, src srcVar, boolean z, String str2, sr9 sr9Var, int i) {
        this.q = (byte) 3;
        this.v = str;
        this.w = srcVar;
        this.t = z;
        this.y = str2;
        this.x = sr9Var;
        this.u = i;
    }

    public /* synthetic */ rf1(boolean z, Object obj, Object obj2, Object obj3, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = z;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.y = cz2Var;
        this.u = i;
    }
}
