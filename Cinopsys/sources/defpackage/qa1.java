package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qa1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ nb1 u;

    public /* synthetic */ qa1(String str, nb1 nb1Var, byte b) {
        this.q = b;
        this.t = str;
        this.u = nb1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        nb1 nb1Var = this.u;
        String str = this.t;
        l8e l8eVar = (l8e) obj;
        switch (b) {
            case 0:
                l8eVar.getClass();
                j8e.b(l8eVar, str, new ia1(nb1Var, (byte) 4));
                break;
            default:
                l8eVar.getClass();
                j8e.r(l8eVar, 0);
                j8e.e(l8eVar, str, new ia1(nb1Var, (byte) 5));
                j8e.l(l8eVar, bn1.N(new ei3(str, new ia1(nb1Var, (byte) 6))));
                break;
        }
        return woiVar;
    }
}
