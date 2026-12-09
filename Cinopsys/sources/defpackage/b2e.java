package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b2e implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ tdb u;
    public final /* synthetic */ tdb v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ gt5 x;

    public /* synthetic */ b2e(mx6 mx6Var, tdb tdbVar, tdb tdbVar2, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = tdbVar;
        this.v = tdbVar2;
        this.w = gt5Var;
        this.x = gt5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                h1e h1eVar = new h1e((byte) 0);
                mx6 mx6Var = this.t;
                nk7Var.t0(((k0) mx6Var).size(), new pyd(h1eVar, mx6Var, (byte) 5), null, new n2e(mx6Var, (byte) 0), new cz2(-1117249557, true, new m2e(mx6Var, this.u, this.v, this.w, this.x, (byte) 1)));
                break;
            default:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                h1e h1eVar2 = new h1e((byte) 2);
                mx6 mx6Var2 = this.t;
                mn7Var.u0(((k0) mx6Var2).size(), new pyd(h1eVar2, mx6Var2, (byte) 4), new n2e(mx6Var2, (byte) 1), new cz2(802480018, true, new m2e(mx6Var2, this.u, this.v, this.w, this.x, (byte) 0)));
                break;
        }
        return woiVar;
    }
}
