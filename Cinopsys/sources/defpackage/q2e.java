package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q2e implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ p2e t;

    public /* synthetic */ q2e(p2e p2eVar, byte b) {
        this.q = b;
        this.t = p2eVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        p2e p2eVar = this.t;
        switch (b) {
            case 0:
                rvb rvbVar = (rvb) obj;
                rvbVar.getClass();
                return (String) p2eVar.r.get(dbb.J(rvbVar));
            case 1:
                rvb rvbVar2 = (rvb) obj;
                rvbVar2.getClass();
                return (Integer) p2eVar.m.get(dbb.J(rvbVar2));
            case 2:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                return ul8.X(za8Var.e, p2eVar.q);
            default:
                za8 za8Var2 = (za8) obj;
                za8Var2.getClass();
                n58 n58Var = (n58) jk8.R(za8Var2.b, p2eVar.y);
                int i = n58Var.b;
                return Float.valueOf(i == 0 ? 0.0f : n58Var.a / i);
        }
    }
}
