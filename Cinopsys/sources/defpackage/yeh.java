package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yeh implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ weh u;

    public /* synthetic */ yeh(gt5 gt5Var, weh wehVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = wehVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        weh wehVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(Integer.valueOf(wehVar.a));
                break;
            default:
                String str = wehVar.b;
                String str2 = wehVar.e;
                gt5Var.j(new pgb(str, str2 != null ? "https://image.tmdb.org/t/p/w185".concat(str2) : null, null, Integer.valueOf(wehVar.a)));
                break;
        }
        return woiVar;
    }
}
