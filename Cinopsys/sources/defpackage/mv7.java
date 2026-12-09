package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mv7 extends xba {
    public final String g;
    public final String h;

    public mv7(String str, String str2) {
        this.g = str;
        this.h = str2;
    }

    @Override // defpackage.xba
    public final void a(dm dmVar) {
        dmVar.a++;
        xba xbaVar = this.b;
        while (xbaVar != null) {
            xba xbaVar2 = xbaVar.e;
            xbaVar.a(dmVar);
            xbaVar = xbaVar2;
        }
        dmVar.a--;
    }

    @Override // defpackage.xba
    public final String h() {
        return cg5.n("destination=", this.g, ", title=", this.h);
    }
}
