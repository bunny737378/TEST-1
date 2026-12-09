package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dy9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qh9 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ String w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dy9(qh9 qh9Var, et5 et5Var, et5 et5Var2, String str, boolean z, int i, int i2, byte b) {
        this.q = b;
        this.t = qh9Var;
        this.u = et5Var;
        this.v = et5Var2;
        this.w = str;
        this.x = z;
        this.y = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                xg7.O(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK, this.y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                c6e.i(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2, this.y);
                break;
        }
        return woiVar;
    }
}
