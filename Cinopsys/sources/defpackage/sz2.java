package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sz2 implements wt5 {
    public static final sz2 q = new sz2();

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        wl2 wl2Var = (wl2) obj;
        long j = wl2Var.a;
        ut5 ut5Var = (ut5) obj2;
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Number) obj4).intValue();
        ut5Var.getClass();
        byte b = 2;
        if ((iIntValue & 6) == 0) {
            i = (uu5Var.f(j) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            ick.c(ted.b.a(wl2Var), ul8.N(-824975258, new jf2(ut5Var, b), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
