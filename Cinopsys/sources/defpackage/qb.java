package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qb implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ qb(et5 et5Var, String str) {
        this.q = (byte) 6;
        this.u = et5Var;
        this.t = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.t;
        et5 et5Var = this.u;
        l8e l8eVar = (l8e) obj;
        switch (b) {
            case 0:
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                j8e.r(l8eVar, 0);
                j8e.e(l8eVar, null, new ga(et5Var, (byte) 1));
                break;
            case 1:
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                j8e.r(l8eVar, 0);
                j8e.e(l8eVar, null, new ga(et5Var, (byte) 2));
                break;
            case 2:
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                j8e.e(l8eVar, null, new ga(et5Var, (byte) 19));
                break;
            case 3:
                l8eVar.getClass();
                j8e.l(l8eVar, bn1.N(new ei3(str, new ga(et5Var, (byte) 21))));
                break;
            case 4:
                l8eVar.getClass();
                j8e.e(l8eVar, str, new ga(et5Var, (byte) 29));
                break;
            case 5:
                j8e.y(l8eVar, 1.0f);
                if (str != null) {
                    j8e.j(l8eVar, str);
                }
                j8e.e(l8eVar, null, new c4c(et5Var, (byte) 5));
                break;
            default:
                l8eVar.getClass();
                if (et5Var != null) {
                    j8e.j(l8eVar, str);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ qb(byte b, et5 et5Var, String str) {
        this.q = b;
        this.t = str;
        this.u = et5Var;
    }
}
