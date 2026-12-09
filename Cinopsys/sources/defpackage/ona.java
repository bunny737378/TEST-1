package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ona implements a67 {
    @Override // defpackage.a67
    public final obd a(dzc dzcVar) {
        bad badVar = dzcVar.e;
        ead eadVar = badVar.d;
        if (!e77.i(badVar.b, "DELETE") || eadVar == null || eadVar.b() != null || eadVar.a() != 0) {
            return dzcVar.b(badVar);
        }
        bm2 bm2VarA = badVar.a();
        bm2VarA.l("DELETE", null);
        ((na6) bm2VarA.v).c("Content-Length");
        return dzcVar.b(new bad(bm2VarA));
    }
}
