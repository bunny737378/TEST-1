package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wph {
    public i0h a;
    public vph b = vph.q;

    public final void a() {
        c0h c0hVar;
        if (this.b == vph.q) {
            m17.c("ToolbarRequester is not initialized.");
        }
        i0h i0hVar = this.a;
        if (i0hVar == null || !i0hVar.F) {
            return;
        }
        p4g p4gVar = i0hVar.M;
        if ((p4gVar == null || !p4gVar.c()) && (c0hVar = (c0h) bki.p(i0hVar, d0h.b)) != null) {
            i0hVar.M = i53.A(i0hVar.h1(), null, lc3.v, new sec((byte) 12, (ja3) null, (Object) i0hVar, (Object) c0hVar), 1);
        }
    }
}
