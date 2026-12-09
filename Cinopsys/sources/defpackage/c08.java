package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c08 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c08(sr9 sr9Var, fje fjeVar, int i, int i2) {
        this.q = (byte) 2;
        this.u = sr9Var;
        this.t = fjeVar;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.w;
        byte b3 = this.v;
        Object obj3 = this.t;
        sr9 sr9Var = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                a18.c((String) obj3, sr9Var, (uu5) obj, nal.K(b3 | 1), b2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                waa.b((String) obj3, sr9Var, (uu5) obj, nal.K(b3 | 1), b2);
                break;
            default:
                ((Integer) obj2).getClass();
                s8g.a(sr9Var, (fje) obj3, (uu5) obj, nal.K(b3 | 1), b2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c08(String str, sr9 sr9Var, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = sr9Var;
        this.v = i;
        this.w = i2;
    }
}
