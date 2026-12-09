package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hy9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xt5 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ hy9(xt5 xt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = xt5Var;
        this.u = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        Integer numB;
        Integer numW;
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        switch (b) {
            case 0:
                dw6 dw6Var = (dw6) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                String str = (String) obj3;
                dw6Var.getClass();
                nv9 nv9Var = ((nz9) e4aVar.getValue()).d;
                if (nv9Var != null && (numB = gk7.B(nv9Var)) != null) {
                    this.t.q(numB, wh9.t, dw6Var, num, str);
                }
                break;
            default:
                dw6 dw6Var2 = (dw6) obj;
                Integer num2 = (Integer) obj2;
                num2.getClass();
                String str2 = (String) obj3;
                dw6Var2.getClass();
                cte cteVar = ((nxe) e4aVar.getValue()).d;
                if (cteVar != null && (numW = h7e.W(cteVar)) != null) {
                    this.t.q(numW, wh9.u, dw6Var2, num2, str2);
                }
                break;
        }
        return woiVar;
    }
}
