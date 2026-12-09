package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ik0 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ jw6 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ ik0(jw6 jw6Var, String str, et5 et5Var, int i) {
        this.u = jw6Var;
        this.t = str;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        jw6 jw6Var = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                ok0.f(nal.K(385), et5Var, uu5Var, jw6Var, str);
                break;
            default:
                qf2.b(nal.K(1), et5Var, uu5Var, jw6Var, str);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ik0(String str, jw6 jw6Var, et5 et5Var, int i) {
        this.t = str;
        this.u = jw6Var;
        this.v = et5Var;
    }
}
