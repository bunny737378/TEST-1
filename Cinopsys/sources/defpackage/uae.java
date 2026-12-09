package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class uae implements igc {
    public final /* synthetic */ byte q;
    public final igc t;
    public final igc u;

    public /* synthetic */ uae(igc igcVar, igc igcVar2, byte b) {
        this.q = b;
        this.t = igcVar;
        this.u = igcVar2;
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        igc igcVar = this.u;
        igc igcVar2 = this.t;
        switch (b) {
            case 0:
                return new tae((sah) igcVar2.get(), (gwi) igcVar.get());
            default:
                return new xbe((rge) igcVar2.get(), (rge) igcVar.get());
        }
    }
}
