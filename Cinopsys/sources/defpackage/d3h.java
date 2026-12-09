package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d3h implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z2h t;

    public /* synthetic */ d3h(z2h z2hVar, byte b) {
        this.q = b;
        this.t = z2hVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        z2h z2hVar = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf(!z2hVar.A);
            case 1:
                c4h c4hVarB = z2h.b(z2hVar.l().a, ual.c(0, z2hVar.l().a.t.length()));
                z2hVar.c.j(c4hVarB);
                long j = c4hVarB.b;
                z2hVar.v = new h5h(j);
                z2hVar.t = c4h.a(z2hVar.t, null, j, 5);
                z2hVar.e(true);
                return woiVar;
            default:
                et5 et5Var = z2hVar.f;
                if (et5Var != null) {
                    et5Var.b();
                }
                return woiVar;
        }
    }
}
