package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q38 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q38(qw7 qw7Var, t5h t5hVar, int i, int i2, int i3) {
        this.w = qw7Var;
        this.x = t5hVar;
        this.u = i;
        this.t = i2;
        this.v = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(this.t | 1);
                yg7.g((qw7) obj4, (t5h) obj3, this.u, (uu5) obj, iK, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(25009);
                ((pbg) obj4).w(this.t, this.u, this.v, (ym2) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q38(pbg pbgVar, int i, int i2, int i3, ym2 ym2Var, int i4) {
        this.w = pbgVar;
        this.t = i;
        this.u = i2;
        this.v = i3;
        this.x = ym2Var;
    }
}
