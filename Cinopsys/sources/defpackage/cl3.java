package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cl3 extends xba {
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
