package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ind implements ut5 {
    public static final ind t = new ind(0);
    public static final ind u = new ind(1);
    public final /* synthetic */ byte q;

    public /* synthetic */ ind(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String str;
        qt5 qt5Var;
        switch (this.q) {
            case 0:
                long j = ((wl2) obj2).a;
                return j == 16 ? Boolean.FALSE : Integer.valueOf(rn3.Y(j));
            default:
                k4 k4Var = (k4) obj;
                k4 k4Var2 = (k4) obj2;
                if (k4Var == null || (str = k4Var.a) == null) {
                    str = k4Var2.a;
                }
                if (k4Var == null || (qt5Var = k4Var.b) == null) {
                    qt5Var = k4Var2.b;
                }
                return new k4(str, qt5Var);
        }
    }
}
