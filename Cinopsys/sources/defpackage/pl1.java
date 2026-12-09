package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pl1 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ float v;
    public final /* synthetic */ Object w;

    public /* synthetic */ pl1(String str, boolean z, float f, sr9 sr9Var, int i) {
        this.w = str;
        this.t = z;
        this.v = f;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                dm1.d((String) obj3, this.t, this.v, this.u, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                wj7.j(this.t, (t8g) obj3, this.u, this.v, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ pl1(boolean z, t8g t8gVar, sr9 sr9Var, float f, int i) {
        this.t = z;
        this.w = t8gVar;
        this.u = sr9Var;
        this.v = f;
    }
}
