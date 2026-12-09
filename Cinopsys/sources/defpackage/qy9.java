package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qy9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ qy9(byte b, gt5 gt5Var, boolean z) {
        this.q = b;
        this.t = z;
        this.u = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        boolean z = this.t;
        String str = (String) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                bool.getClass();
                str.getClass();
                if (!z) {
                    gt5Var.j(new ov9(str));
                } else {
                    gt5Var.j(new uv9(str));
                }
                break;
            default:
                boolean zBooleanValue = bool.booleanValue();
                str.getClass();
                if (!z) {
                    gt5Var.j(new tud(str, zBooleanValue));
                } else {
                    gt5Var.j(new tvd(str, zBooleanValue));
                }
                break;
        }
        return woiVar;
    }
}
