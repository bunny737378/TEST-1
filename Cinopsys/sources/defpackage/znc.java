package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class znc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ snc t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ znc(snc sncVar, et5 et5Var, gt5 gt5Var) {
        this.q = (byte) 1;
        this.t = sncVar;
        this.u = et5Var;
        this.v = gt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        snc sncVar = this.t;
        gt5 gt5Var = this.v;
        et5 et5Var = this.u;
        switch (b) {
            case 0:
                et5Var.b();
                boolean zF = sncVar.F();
                String str = sncVar.c;
                String str2 = sncVar.a;
                gt5Var.j(zF ? new bu9(str2, str) : new vre(str2, str));
                return woiVar;
            case 1:
                wh9 wh9Var = sncVar.F() ? wh9.t : wh9.u;
                et5Var.b();
                Integer num = sncVar.q;
                if (num != null) {
                    gt5Var.j(new nf0(num.intValue(), wh9Var, sncVar.a));
                    return woiVar;
                }
                ds.r("Required value was null.");
                return null;
            default:
                et5Var.b();
                gt5Var.j(new oyb(c1e.z, (String) null, sncVar.a, sncVar.F() ? wh9.t : wh9.u, sncVar.c, (String) null, (String) null, (Integer) null, (Integer) null, 482));
                return woiVar;
        }
    }

    public /* synthetic */ znc(et5 et5Var, gt5 gt5Var, snc sncVar, byte b) {
        this.q = b;
        this.u = et5Var;
        this.v = gt5Var;
        this.t = sncVar;
    }
}
