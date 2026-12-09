package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jk0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ jk0(gr3 gr3Var, Long l, int i, lr3 lr3Var, sr9 sr9Var, long j, int i2) {
        this.q = (byte) 1;
        this.v = gr3Var;
        this.w = l;
        this.t = i;
        this.x = lr3Var;
        this.y = sr9Var;
        this.u = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ok0.c((z71) obj6, (uj0) obj5, (sbk) obj4, this.u, (s1b) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(199681);
                ((gr3) obj6).a((Long) obj5, this.t, (lr3) obj4, (sr9) obj3, this.u, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                dbb.d((lke) obj6, (fz1) obj5, (d17) obj4, this.u, (uub) obj3, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ jk0(Object obj, Object obj2, Object obj3, long j, Object obj4, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.u = j;
        this.y = obj4;
        this.t = i;
    }
}
