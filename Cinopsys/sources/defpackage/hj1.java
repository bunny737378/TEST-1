package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hj1 implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ lib t;
    public final /* synthetic */ int u;
    public final /* synthetic */ lib v;

    public /* synthetic */ hj1(lib libVar, int i, lib libVar2) {
        this.t = libVar;
        this.u = i;
        this.v = libVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        lib libVar = this.v;
        int i = this.u;
        lib libVar2 = this.t;
        kib kibVar = (kib) obj;
        switch (b) {
            case 0:
                kibVar.getClass();
                kib.k(kibVar, libVar2, 0L);
                kibVar.g(libVar, i, 0, 0.0f);
                break;
            default:
                kibVar.getClass();
                kibVar.g(libVar2, i - libVar2.q, 0, 0.0f);
                kibVar.g(libVar, i - libVar.q, libVar2.t, 0.0f);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hj1(lib libVar, lib libVar2, int i) {
        this.t = libVar;
        this.v = libVar2;
        this.u = i;
    }
}
