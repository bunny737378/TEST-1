package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xe1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s3h t;

    public /* synthetic */ xe1(s3h s3hVar, int i, byte b) {
        this.q = b;
        this.t = s3hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        s3h s3hVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                dbg.v(s3hVar, uu5Var, nal.K(9));
                break;
            default:
                dbg.u(s3hVar, uu5Var, nal.K(9));
                break;
        }
        return woiVar;
    }
}
