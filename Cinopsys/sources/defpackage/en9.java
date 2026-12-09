package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class en9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hn9 t;
    public final /* synthetic */ String u;

    public /* synthetic */ en9(hn9 hn9Var, String str, byte b) {
        this.q = b;
        this.t = hn9Var;
        this.u = str;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        String str = this.u;
        hn9 hn9Var = this.t;
        switch (b) {
            case 0:
                p6b p6bVarF = hn9Var.f(str);
                mb5 mb5Var = hn9Var.b;
                mb5Var.l(p6bVarF);
                mb5Var.l(hn9Var.c(str));
                return woi.a;
            case 1:
                p6b p6bVarF2 = hn9Var.f(str);
                mb5 mb5Var2 = hn9Var.b;
                if (!hn9Var.b(p6bVarF2)) {
                    return null;
                }
                try {
                    return (dp9) hn9.e.b(dp9.Companion.serializer(), hn9Var.e(p6bVarF2));
                } catch (IllegalArgumentException e) {
                    ef8 ef8Var = hn9Var.d;
                    leg.X0(ef8Var.a, null, cg5.n("Dropping unreadable outbox row ", str, ": ", e.getMessage()), false);
                    mb5Var2.l(p6bVarF2);
                    mb5Var2.l(hn9Var.c(str));
                    return null;
                }
            default:
                p6b p6bVarC = hn9Var.c(str);
                if (!hn9Var.b(p6bVarC)) {
                    return new tn9(0, 0, 0);
                }
                try {
                    return (tn9) hn9.e.b(tn9.Companion.serializer(), hn9Var.e(p6bVarC));
                } catch (Exception unused) {
                    return new tn9(0, 0, 0);
                }
        }
    }
}
