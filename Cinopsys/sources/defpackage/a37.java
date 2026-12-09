package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a37 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lib t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    public /* synthetic */ a37(lib libVar, int i, int i2, byte b) {
        this.q = b;
        this.t = libVar;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        int i2 = this.u;
        lib libVar = this.t;
        kib kibVar = (kib) obj;
        switch (b) {
            case 0:
                kibVar.g(libVar, i2, i, 0.0f);
                break;
            default:
                kibVar.g(libVar, i2, i, 0.0f);
                break;
        }
        return woiVar;
    }
}
