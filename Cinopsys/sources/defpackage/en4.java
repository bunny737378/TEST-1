package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class en4 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ short u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ en4(sr9 sr9Var, cz2 cz2Var, cz2 cz2Var2, int i, int i2) {
        this.q = (byte) 0;
        this.t = sr9Var;
        this.w = cz2Var;
        this.x = cz2Var2;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.u;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                in4.e(this.t, (cz2) obj4, (cz2) obj3, (uu5) obj, iK, this.v);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                byte b2 = this.v;
                dr4.b(iK2, b2, (et5) obj3, (uu5) obj, this.t, (String) obj4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(s | 1);
                a7e.o0((String) obj4, (String) obj3, this.t, (uu5) obj, iK3, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ en4(String str, Object obj, sr9 sr9Var, int i, int i2, byte b) {
        this.q = b;
        this.w = str;
        this.x = obj;
        this.t = sr9Var;
        this.u = i;
        this.v = i2;
    }
}
