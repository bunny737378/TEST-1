package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tpa implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ byte w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tpa(String str, boolean z, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = z;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.w;
        byte b3 = this.v;
        boolean z = this.u;
        String str = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        int i = b3 | 1;
        switch (b) {
            case 0:
                k2a.o(str, z, uu5Var, nal.K(i), b2);
                break;
            default:
                k2a.m(str, z, uu5Var, nal.K(i), b2);
                break;
        }
        return woiVar;
    }
}
