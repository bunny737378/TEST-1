package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k9h implements id7 {
    public static final k9h a = new k9h();
    public static final zj7 b = e77.H(ip7.t, new neg(22));

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVarE = e();
        h13 h13VarC = jv3Var.c(i9eVarE);
        long jE = 0;
        boolean z = false;
        while (true) {
            k9h k9hVar = a;
            int iK = h13VarC.k(k9hVar.e());
            if (iK == -1) {
                h13VarC.a(i9eVarE);
                if (z) {
                    return new du3(jE);
                }
                throw new aq9("nanoseconds", e().a());
            }
            if (iK != 0) {
                yy1.K0(iK);
                throw null;
            }
            jE = h13VarC.E(k9hVar.e(), 0);
            z = true;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        du3 du3Var = (du3) obj;
        du3Var.getClass();
        i9e i9eVarE = e();
        i13 i13VarC = yp4Var.c(i9eVarE);
        i13VarC.j(a.e(), 0, du3Var.d);
        i13VarC.a(i9eVarE);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return (i9e) b.getValue();
    }
}
