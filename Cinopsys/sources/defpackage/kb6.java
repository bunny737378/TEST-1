package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kb6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ int v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ Object x;

    public /* synthetic */ kb6(mx6 mx6Var, boolean z, tdb tdbVar, gt5 gt5Var, int i) {
        this.q = (byte) 2;
        this.t = mx6Var;
        this.u = z;
        this.x = tdbVar;
        this.w = gt5Var;
        this.v = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean z = false;
        woi woiVar = woi.a;
        int i = this.v;
        gt5 gt5Var = this.w;
        Object obj2 = this.x;
        boolean z2 = this.u;
        Object obj3 = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                Integer num = (Integer) obj2;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, (String) obj3);
                if (z2) {
                    if (num != null && i == num.intValue()) {
                        z = true;
                    }
                    j8e.s(l8eVar, z);
                    j8e.e(l8eVar, null, new pf(gt5Var, i, (byte) 5));
                }
                break;
            case 1:
                String str = (String) obj2;
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.r(l8eVar2, 0);
                j8e.e(l8eVar2, (String) obj3, new pf(gt5Var, i, (byte) 14));
                if (z2 && i > 1) {
                    j8e.l(l8eVar2, bn1.N(new ei3(str, new pf(gt5Var, i, (byte) 15))));
                }
                break;
            default:
                mx6 mx6Var = (mx6) obj3;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(((k0) mx6Var).size(), new pyd(new h1e((byte) 6), mx6Var, (byte) 3), null, new nv1(mx6Var, (byte) 28), new cz2(-1117249557, true, new l2e(mx6Var, (tdb) obj2, gt5Var, b2)));
                if (z2) {
                    nk7.s0(nk7Var, null, new ss(i, (byte) 29), ihk.J, 5);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ kb6(String str, boolean z, int i, Object obj, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = str;
        this.u = z;
        this.v = i;
        this.x = obj;
        this.w = gt5Var;
    }
}
