package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z17 extends b4 {
    public final /* synthetic */ String a;
    public final /* synthetic */ e4a b;
    public final /* synthetic */ e4a c;
    public final /* synthetic */ e4a d;

    public z17(String str, e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.a = str;
        this.b = e4aVar;
        this.c = e4aVar2;
        this.d = e4aVar3;
    }

    @Override // defpackage.b4
    public final void b(qgk qgkVar, wkb wkbVar) {
        qgkVar.getClass();
        vc7 vc7Var = ef8.b;
        leg.X0("InlineTrailerPlayer", null, "playback error videoKey=" + this.a + " error=" + wkbVar, false);
        this.d.setValue(wkbVar);
    }

    @Override // defpackage.b4
    public final void c(qgk qgkVar) {
        qgkVar.getClass();
        this.b.setValue(qgkVar);
        ((wgk) qgkVar).c(0.0f, this.a);
    }

    @Override // defpackage.b4
    public final void d(qgk qgkVar, xkb xkbVar) {
        qgkVar.getClass();
        if (xkbVar == xkb.u) {
            this.c.setValue(Boolean.TRUE);
        }
    }
}
