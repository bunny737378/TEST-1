package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class koc implements et5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ koc(int i, ws4 ws4Var, et5 et5Var, hc3 hc3Var, qx3 qx3Var) {
        this.v = i;
        this.t = ws4Var;
        this.w = et5Var;
        this.u = hc3Var;
        this.x = qx3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.x;
        Object obj2 = this.u;
        Object obj3 = this.w;
        Object obj4 = this.t;
        int i = this.v;
        switch (b) {
            case 0:
                wt5 wt5Var = (wt5) obj4;
                String str = (String) obj2;
                snc sncVar = (snc) obj;
                ((et5) obj3).b();
                Integer numValueOf = Integer.valueOf(i);
                String strX = sncVar.y;
                if (strX == null) {
                    strX = sncVar.x();
                }
                wt5Var.n(str, numValueOf, strX, sncVar.c());
                break;
            case 1:
                wt5 wt5Var2 = (wt5) obj4;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                String str4 = (String) obj;
                if (wt5Var2 != null) {
                    wt5Var2.n(str2, Integer.valueOf(i), str3, str4);
                }
                break;
            default:
                et5 et5Var = (et5) obj3;
                hc3 hc3Var = (hc3) obj2;
                qx3 qx3Var = (qx3) obj;
                if (i != bn1.G((ws4) obj4)) {
                    i53.A(hc3Var, null, null, new mj6(qx3Var, i, null, (byte) 11), 3);
                } else {
                    et5Var.b();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ koc(et5 et5Var, wt5 wt5Var, String str, int i, snc sncVar) {
        this.w = et5Var;
        this.t = wt5Var;
        this.u = str;
        this.v = i;
        this.x = sncVar;
    }

    public /* synthetic */ koc(wt5 wt5Var, String str, int i, String str2, String str3) {
        this.t = wt5Var;
        this.u = str;
        this.v = i;
        this.w = str2;
        this.x = str3;
    }
}
