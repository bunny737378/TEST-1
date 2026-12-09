package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bp4 extends xba {
    public String g;

    @Override // defpackage.xba
    public final void a(dm dmVar) {
        xba xbaVar = this.b;
        while (xbaVar != null) {
            xba xbaVar2 = xbaVar.e;
            xbaVar.a(dmVar);
            xbaVar = xbaVar2;
        }
    }
}
