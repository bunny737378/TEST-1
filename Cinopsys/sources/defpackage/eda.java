package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eda implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ Object v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eda(yk0 yk0Var, String str, int i, int i2) {
        this.v = yk0Var;
        this.t = str;
        this.u = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.u;
        Object obj3 = this.v;
        String str = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                xg7.T((yk0) obj3, str, (uu5) obj, nal.K(1), b2);
                break;
            default:
                ((Integer) obj2).getClass();
                z6e.E(str, (String) obj3, (uu5) obj, nal.K(b2 | 1));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eda(String str, String str2, int i) {
        this.t = str;
        this.v = str2;
        this.u = i;
    }
}
