package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sk3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rk3 t;
    public final /* synthetic */ String u;

    public /* synthetic */ sk3(rk3 rk3Var, String str, byte b) {
        this.q = b;
        this.t = rk3Var;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strB;
        String strA;
        String strA2;
        String strB2;
        byte b = this.q;
        String str = this.u;
        rk3 rk3Var = this.t;
        mi3 mi3Var = (mi3) obj;
        switch (b) {
            case 0:
                mi3Var.getClass();
                if (rk3Var == null || (strB = rk3Var.b()) == null) {
                    strB = mi3Var.a;
                }
                if (rk3Var != null && (strA = rk3Var.a()) != null) {
                    str = strA;
                }
                return new mi3(strB, str);
            default:
                mi3Var.getClass();
                if (rk3Var != null && (strB2 = rk3Var.b()) != null) {
                    str = strB2;
                }
                if (rk3Var == null || (strA2 = rk3Var.a()) == null) {
                    strA2 = mi3Var.b;
                }
                return new mi3(str, strA2);
        }
    }
}
