package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u6g implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ l8g t;
    public final /* synthetic */ a6a u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ u6g(l8g l8gVar, a6a a6aVar, boolean z, byte b) {
        this.q = b;
        this.t = l8gVar;
        this.u = a6aVar;
        this.v = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.v;
        a6a a6aVar = this.u;
        l8g l8gVar = this.t;
        switch (b) {
            case 0:
                gf5 gf5Var = (gf5) obj;
                gf5Var.getClass();
                h9g.o(l8gVar, a6aVar, h6e.y0(gf5Var), z);
                break;
            default:
                e9g e9gVar = (e9g) obj;
                e9gVar.getClass();
                h9g.o(l8gVar, a6aVar, e9gVar, z);
                break;
        }
        return woiVar;
    }
}
