package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l5 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lib t;
    public final /* synthetic */ int u;

    public /* synthetic */ l5(lib libVar, int i, byte b) {
        this.q = b;
        this.t = libVar;
        this.u = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        lib libVar = this.t;
        kib kibVar = (kib) obj;
        switch (b) {
            case 0:
                kibVar.g(libVar, -i, 0, 0.0f);
                break;
            case 1:
                kibVar.g(libVar, 0, -i, 0.0f);
                break;
            case 2:
                kibVar.getClass();
                kib.m(kibVar, libVar, i, 0);
                break;
            case 3:
                kibVar.getClass();
                kib.m(kibVar, libVar, i, 0);
                break;
            case 4:
                kibVar.getClass();
                kibVar.g(libVar, 0, i, 0.0f);
                break;
            case 5:
                kibVar.getClass();
                kib.m(kibVar, libVar, (-i) / 2, 0);
                break;
            case 6:
                kibVar.getClass();
                kibVar.g(libVar, 0, -i, 0.0f);
                break;
            case 7:
                kibVar.getClass();
                kibVar.g(libVar, 0, i, 0.0f);
                break;
            case 8:
                kibVar.getClass();
                kibVar.g(libVar, i, 0, 0.0f);
                break;
            case 9:
                kibVar.getClass();
                kibVar.g(libVar, (i - libVar.q) / 2, (i - libVar.t) / 2, 0.0f);
                break;
            default:
                kibVar.getClass();
                kibVar.g(libVar, 0, -i, 0.0f);
                break;
        }
        return woiVar;
    }
}
