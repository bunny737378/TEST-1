package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qx1 implements vt5 {
    public static final qx1 t = new qx1(0);
    public static final qx1 u = new qx1(1);
    public final /* synthetic */ byte q;

    public /* synthetic */ qx1(byte b) {
        this.q = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                try {
                    bvc.B((obd) obj2);
                    break;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return woiVar;
            default:
                ph4 ph4Var = (ph4) obj;
                long j = ((rma) obj2).a;
                long j2 = ((wl2) obj3).a;
                kuf kufVar = kuf.a;
                ph4.X0(ph4Var, j2, ph4Var.y0(4.0f) / 2.0f, j, 0.0f, null, 0, 120);
                return woiVar;
        }
    }
}
