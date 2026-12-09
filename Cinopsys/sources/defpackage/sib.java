package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sib implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ l8a t;
    public final /* synthetic */ wib u;

    public /* synthetic */ sib(l8a l8aVar, wib wibVar) {
        this.t = l8aVar;
        this.u = wibVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        wib wibVar = this.u;
        l8a l8aVar = this.t;
        switch (b) {
            case 0:
                if (wibVar.e == null) {
                    l8aVar.h();
                } else {
                    l8aVar.f();
                }
                break;
            default:
                l8aVar.h();
                l8aVar.n(wibVar.a);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sib(wib wibVar, l8a l8aVar) {
        this.u = wibVar;
        this.t = l8aVar;
    }
}
