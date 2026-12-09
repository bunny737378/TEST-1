package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u2g implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ String u;

    public /* synthetic */ u2g(byte b, String str, boolean z) {
        this.q = b;
        this.t = z;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.u;
        boolean z = this.t;
        l8e l8eVar = (l8e) obj;
        switch (b) {
            case 0:
                l8eVar.getClass();
                if (z) {
                    j8e.r(l8eVar, 0);
                }
                j8e.j(l8eVar, str);
                break;
            default:
                l8eVar.getClass();
                if (z) {
                    j8e.u(l8eVar, str);
                }
                break;
        }
        return woiVar;
    }
}
