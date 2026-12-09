package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bs9 implements id7 {
    public static final bs9 a = new bs9();
    public static final zj7 b = e77.H(ip7.t, new gq9(1));

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVarE = e();
        h13 h13VarC = jv3Var.c(i9eVarE);
        boolean z = false;
        int iT = 0;
        while (true) {
            bs9 bs9Var = a;
            int iK = h13VarC.k(bs9Var.e());
            if (iK == -1) {
                h13VarC.a(i9eVarE);
                if (z) {
                    return new bu3(iT);
                }
                throw new aq9("months", e().a());
            }
            if (iK != 0) {
                yy1.K0(iK);
                throw null;
            }
            iT = h13VarC.t(bs9Var.e(), 0);
            z = true;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bu3 bu3Var = (bu3) obj;
        bu3Var.getClass();
        i9e i9eVarE = e();
        i13 i13VarC = yp4Var.c(i9eVarE);
        i13VarC.v(0, bu3Var.d, a.e());
        i13VarC.a(i9eVarE);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return (i9e) b.getValue();
    }
}
