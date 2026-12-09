package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ada implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;

    public /* synthetic */ ada(int i, int i2, String str) {
        this.t = str;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                xg7.W(i, nal.K(1), uu5Var, str);
                break;
            default:
                num.intValue();
                aab.d(nal.K(i | 1), uu5Var, str);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ada(String str, int i) {
        this.t = str;
        this.u = i;
    }
}
