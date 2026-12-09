package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t3d implements koa {
    public final /* synthetic */ byte q;
    public final /* synthetic */ h4d t;

    public /* synthetic */ t3d(h4d h4dVar, byte b) {
        this.q = b;
        this.t = h4dVar;
    }

    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        byte b = this.q;
        h4d h4dVar = this.t;
        switch (b) {
            case 0:
                nflVar.getClass();
                if (!nflVar.j()) {
                    vc7 vc7Var = ef8.b;
                } else {
                    h4dVar.a.a().b(new t3d(h4dVar, (byte) 1));
                    vc7 vc7Var2 = ef8.b;
                }
                break;
            default:
                nflVar.getClass();
                h4dVar.b.f();
                break;
        }
    }
}
