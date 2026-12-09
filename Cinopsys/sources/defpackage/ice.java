package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ice implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jw6 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ boolean y;

    public /* synthetic */ ice(jw6 jw6Var, String str, String str2, boolean z, gt5 gt5Var, boolean z2, int i, byte b) {
        this.q = b;
        this.t = jw6Var;
        this.u = str;
        this.v = str2;
        this.w = z;
        this.x = gt5Var;
        this.y = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                s6e.r(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                a7e.s0(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
