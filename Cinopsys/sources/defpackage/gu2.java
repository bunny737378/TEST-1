package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gu2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ gu2(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    r4h.b((String) obj3, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.n, uu5Var, 0, 0, 131070);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    fcb.j(0, uu5Var2, ez1.T(((prc) obj3).d, uu5Var2));
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    nrc nrcVar = (nrc) obj3;
                    fcb.j(0, uu5Var3, lt4.x(nrcVar.d, nrcVar.e));
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                src srcVar = (src) obj3;
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    fcb.h(srcVar.d(), srcVar.e(), uu5Var4, 0);
                }
                break;
        }
        return woiVar;
    }
}
