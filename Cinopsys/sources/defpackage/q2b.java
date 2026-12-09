package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q2b implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ u2b t;

    public /* synthetic */ q2b(u2b u2bVar, byte b) {
        this.q = b;
        this.t = u2bVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        int iH;
        int iH2;
        byte b = this.q;
        u2b u2bVar = this.t;
        switch (b) {
            case 0:
                iH = !u2bVar.l.a() ? ((c4b) u2bVar.e.u).h() : u2bVar.s.h();
                break;
            case 1:
                c4b c4bVar = u2bVar.r;
                boolean zA = u2bVar.l.a();
                m2b m2bVar = u2bVar.e;
                if (!zA) {
                    iH2 = ((c4b) m2bVar.u).h();
                } else if (c4bVar.h() != -1) {
                    iH2 = c4bVar.h();
                } else {
                    float fAbs = Math.abs(((b4b) m2bVar.v).h());
                    w04 w04Var = u2bVar.o;
                    v2b v2bVar = w2b.a;
                    if (fAbs >= Math.abs(Math.min(w04Var.y0(56.0f), u2bVar.n() / 2.0f) / u2bVar.n())) {
                        boolean zBooleanValue = ((Boolean) u2bVar.G.getValue()).booleanValue();
                        int i = u2bVar.f;
                        iH2 = zBooleanValue ? i + 1 : i;
                    } else {
                        iH2 = ((c4b) m2bVar.u).h();
                    }
                }
                iH = u2bVar.j(iH2);
                break;
            default:
                iH = u2bVar.m();
                break;
        }
        return Integer.valueOf(iH);
    }
}
