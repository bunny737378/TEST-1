package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qy1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ Object v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qy1(cyf cyfVar, sr9 sr9Var, int i, int i2) {
        this.q = (byte) 1;
        this.v = cyfVar;
        this.t = sr9Var;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.u;
        Object obj3 = this.v;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                bn1.a((sr9) obj4, (gt5) obj3, (uu5) obj, nal.K(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ick.b((cyf) obj3, (sr9) obj4, (uu5) obj, nal.K(7), b2);
                break;
            default:
                ((Integer) obj2).getClass();
                r4h.a((t5h) obj4, (cz2) obj3, (uu5) obj, nal.K(b2 | 1));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qy1(byte b, int i, qt5 qt5Var, Object obj) {
        this.q = b;
        this.t = obj;
        this.v = qt5Var;
        this.u = i;
    }
}
