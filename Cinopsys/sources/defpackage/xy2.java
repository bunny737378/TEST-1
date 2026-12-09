package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xy2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ xy2(lm7 lm7Var, Object obj, int i, Object obj2, int i2) {
        this.q = (byte) 1;
        this.w = lm7Var;
        this.t = obj;
        this.u = i;
        this.v = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        Object obj3 = this.t;
        Object obj4 = this.v;
        woi woiVar = woi.a;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((cz2) obj5).e(obj3, obj4, (uu5) obj, nal.K(i) | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                leg.N((lm7) obj5, this.t, this.u, this.v, (uu5) obj, iK);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(3585);
                e9e.b(this.t, this.u, (vm7) obj4, (cz2) obj5, (uu5) obj, iK2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((ho7) obj4).b(obj3, (cz2) obj5, (uu5) obj, nal.K(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                qgl.d((ns7) obj5, (xs7) obj3, (gt5) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((ekd) obj4).b(obj3, (cz2) obj5, (uu5) obj, nal.K(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                rn3.i((wxf) obj3, (sr9) obj4, (cz2) obj5, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                v7h.H((wdg) obj5, (sr9) obj3, (ut5) obj4, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xy2(ckd ckdVar, Object obj, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.v = ckdVar;
        this.t = obj;
        this.w = cz2Var;
        this.u = i;
    }

    public /* synthetic */ xy2(wxf wxfVar, sr9 sr9Var, cz2 cz2Var, int i) {
        this.q = (byte) 6;
        this.t = wxfVar;
        this.v = sr9Var;
        this.w = cz2Var;
        this.u = i;
    }

    public /* synthetic */ xy2(Object obj, int i, vm7 vm7Var, cz2 cz2Var, int i2) {
        this.q = (byte) 2;
        this.t = obj;
        this.u = i;
        this.v = vm7Var;
        this.w = cz2Var;
    }

    public /* synthetic */ xy2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.w = obj;
        this.t = obj2;
        this.v = obj3;
        this.u = i;
    }
}
