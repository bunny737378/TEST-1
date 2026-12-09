package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tib implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wib t;
    public final /* synthetic */ String u;
    public final /* synthetic */ l8a v;

    public /* synthetic */ tib(wib wibVar, String str, l8a l8aVar, int i, byte b) {
        this.q = b;
        this.t = wibVar;
        this.u = str;
        this.v = l8aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        l8a l8aVar = this.v;
        String str = this.u;
        wib wibVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                vbb.z(wibVar, str, l8aVar, uu5Var, nal.K(1));
                break;
            default:
                vbb.H(wibVar, str, l8aVar, uu5Var, nal.K(7));
                break;
        }
        return woiVar;
    }
}
