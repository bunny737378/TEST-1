package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q2a extends c2i {
    public final /* synthetic */ byte d;
    public final epd e;
    public final tfi f;

    public /* synthetic */ q2a(tfi tfiVar, epd epdVar, byte b) {
        this.d = b;
        this.f = tfiVar;
        this.e = epdVar;
    }

    @Override // defpackage.c2i
    public final void x(tfi tfiVar) {
        byte b = this.d;
        tfi tfiVar2 = this.f;
        epd epdVar = this.e;
        switch (b) {
            case 0:
                ((le3) epdVar).x((r2a) tfiVar2);
                break;
            default:
                epdVar.x((fcd) tfiVar2);
                break;
        }
    }
}
