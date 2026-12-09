package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ww5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ww5(String str, et5 et5Var, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = et5Var;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.v;
        et5 et5Var = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gq4.r(str, et5Var, uu5Var, nal.K(1), b2);
                break;
            default:
                uh7.z(str, et5Var, uu5Var, nal.K(1), b2);
                break;
        }
        return woiVar;
    }
}
