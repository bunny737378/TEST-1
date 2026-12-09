package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kja implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ kja(String str, String str2, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        String str = this.u;
        String str2 = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                k2a.h(str2, str, et5Var, uu5Var, nal.K(1));
                break;
            case 1:
                aab.K(str2, str, et5Var, uu5Var, nal.K(1));
                break;
            default:
                a7e.H(str2, str, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
