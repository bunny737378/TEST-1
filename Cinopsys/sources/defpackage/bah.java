package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bah implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ go t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ aah v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;

    public /* synthetic */ bah(sr9 sr9Var, go goVar, aah aahVar, boolean z, int i) {
        this.q = (byte) 0;
        this.u = sr9Var;
        this.t = goVar;
        this.v = aahVar;
        this.w = z;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oah.c(nal.K(i | 1), this.t, (uu5) obj, this.u, this.v, this.w);
                break;
            case 1:
                ((Integer) obj2).getClass();
                oah.p(nal.K(i | 1), this.t, (uu5) obj, this.u, this.v, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                oah.h(nal.K(i | 1), this.t, (uu5) obj, this.u, this.v, this.w);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bah(go goVar, sr9 sr9Var, aah aahVar, boolean z, int i, byte b) {
        this.q = b;
        this.t = goVar;
        this.u = sr9Var;
        this.v = aahVar;
        this.w = z;
        this.x = i;
    }
}
