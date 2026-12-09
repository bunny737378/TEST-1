package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mu2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;

    public /* synthetic */ mu2(long j, byte b) {
        this.q = b;
        this.t = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        long j = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                ((Number) obj2).intValue();
                uu5Var.i0(1661163043);
                uu5Var.r(false);
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                ((Number) obj2).intValue();
                uu5Var2.i0(2109761096);
                uu5Var2.r(false);
                break;
        }
        return new wl2(j);
    }
}
