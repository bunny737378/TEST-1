package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hz7 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ int v;

    public /* synthetic */ hz7(String str, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = str;
        this.u = et5Var;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        et5 et5Var = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                uh7.y(str, et5Var, uu5Var, nal.K(i | 1));
                break;
            default:
                num.getClass();
                x0e.d(str, et5Var, uu5Var, nal.K(i | 1));
                break;
        }
        return woiVar;
    }
}
