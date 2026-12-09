package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ve2 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ ve2(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(new sz7((String) obj, (String) obj2, (String) obj3));
                return woiVar;
            case 1:
                gt5Var.j(new rma(((jmb) obj2).c));
                return woiVar;
            case 2:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new exd(str, ((Integer) obj2).intValue(), (Integer) obj3, (Integer) null, 8));
                return woiVar;
            case 3:
                String str2 = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                str2.getClass();
                gt5Var.j(new ot4(str2, iIntValue, iIntValue2, null));
                return woiVar;
            case 4:
                String str3 = (String) obj;
                ((Boolean) obj2).getClass();
                str3.getClass();
                gt5Var.j(new cwd(str3));
                return woiVar;
            case 5:
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                g63 g63Var = (g63) obj3;
                ab9Var.getClass();
                sa9Var.getClass();
                k3b k3bVar = (k3b) gt5Var.j(ab9Var);
                int iIntValue3 = ((Number) k3bVar.q).intValue();
                int iIntValue4 = ((Number) k3bVar.t).intValue() - iIntValue3;
                if (iIntValue4 < 1) {
                    iIntValue4 = 1;
                }
                long j = g63Var.a;
                int iG = g63.g(j);
                if (!((iIntValue4 >= 0) & (iG >= 0))) {
                    l17.a("width(" + iIntValue4 + ") and height(" + iG + ") must be >= 0");
                }
                return ab9Var.a0(g63.h(j), g63.g(j), np4.q, new l5(sa9Var.I(h63.h(iIntValue4, iIntValue4, iG, iG)), iIntValue3, (byte) 8));
            default:
                String str4 = (String) obj;
                str4.getClass();
                gt5Var.j(new kte(str4, ((Boolean) obj2).booleanValue(), (qk8) obj3));
                return woiVar;
        }
    }
}
