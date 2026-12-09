package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cd5 t;

    public /* synthetic */ w3c(cd5 cd5Var, byte b) {
        this.q = b;
        this.t = cd5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        cd5 cd5Var = this.t;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    p7e.c(cd5Var.a, cd5Var.b, cd5Var.c, null, null, uu5Var, 0, 24);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    p7e.a(null, ul8.N(618708654, new w3c(cd5Var, objArr == true ? 1 : 0), uu5Var2), uu5Var2, 48, 1);
                }
                break;
        }
        return woiVar;
    }
}
