package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mna implements ut5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ bm2 u;

    public mna(boolean z, boolean z2, bm2 bm2Var) {
        this.q = z;
        this.t = z2;
        this.u = bm2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if ((!this.q || !str.equals("Content-Length")) && (!this.t || !str.equalsIgnoreCase("Proxy-Authorization"))) {
            na6 na6Var = (na6) this.u.v;
            na6Var.getClass();
            i53.w(str);
            i53.x(str2, str);
            i53.j(na6Var, str, str2);
        }
        return woi.a;
    }
}
