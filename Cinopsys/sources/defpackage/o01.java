package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o01 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ byte u;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o01(byte b, int i, int i2, sr9 sr9Var) {
        this.q = b;
        this.t = sr9Var;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.u;
        sr9 sr9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                r01.a(nal.K(b2 | 1), uu5Var, sr9Var);
                break;
            case 1:
                r01.f(nal.K(b2 | 1), uu5Var, sr9Var);
                break;
            case 2:
                p7b.o(b2, nal.K(1), uu5Var, sr9Var);
                break;
            case 3:
                p7b.w(b2, nal.K(1), uu5Var, sr9Var);
                break;
            default:
                ere.e(b2, nal.K(1), uu5Var, sr9Var);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o01(sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = i;
    }
}
