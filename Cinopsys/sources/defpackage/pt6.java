package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pt6 extends xba {
    public String g;
    public String h;

    @Override // defpackage.xba
    public final void a(dm dmVar) {
        xba xbaVar = this.b;
        while (xbaVar != null) {
            xba xbaVar2 = xbaVar.e;
            xbaVar.a(dmVar);
            xbaVar = xbaVar2;
        }
    }

    @Override // defpackage.xba
    public final String h() {
        return cg5.n("destination=", this.g, ", title=", this.h);
    }
}
