package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s9l extends ksk {
    public final /* synthetic */ byte e;
    public final /* synthetic */ eal f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s9l(eal ealVar, a6l a6lVar, byte b) {
        super(a6lVar);
        this.e = b;
        this.f = ealVar;
    }

    @Override // defpackage.ksk
    public final void a() {
        byte b = this.e;
        eal ealVar = this.f;
        switch (b) {
            case 0:
                ealVar.P();
                if (ealVar.r0()) {
                    k2l k2lVar = ((f4l) ealVar.q).x;
                    f4l.m(k2lVar);
                    k2lVar.F.a("Inactivity, disconnecting from the service");
                    ealVar.h0();
                }
                break;
            default:
                k2l k2lVar2 = ((f4l) ealVar.q).x;
                f4l.m(k2lVar2);
                k2lVar2.A.a("Tasks have been queued for a long time");
                break;
        }
    }
}
