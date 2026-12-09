package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wdg {
    public final zdg a;
    public pi7 b;
    public final tdg c;
    public final tdg d;
    public final tdg e;

    /* JADX WARN: Type inference failed for: r2v1, types: [tdg] */
    /* JADX WARN: Type inference failed for: r2v2, types: [tdg] */
    /* JADX WARN: Type inference failed for: r2v3, types: [tdg] */
    public wdg(zdg zdgVar) {
        this.a = zdgVar;
        final byte b = 0;
        this.c = new ut5(this) { // from class: tdg
            public final /* synthetic */ wdg t;

            {
                this.t = this;
            }

            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                byte b2 = b;
                woi woiVar = woi.a;
                wdg wdgVar = this.t;
                switch (b2) {
                    case 0:
                        zdg zdgVar2 = wdgVar.a;
                        ci7 ci7Var = (ci7) obj;
                        pi7 pi7Var = ci7Var.a0;
                        if (pi7Var == null) {
                            pi7Var = new pi7(ci7Var, zdgVar2);
                            ci7Var.a0 = pi7Var;
                        }
                        wdgVar.b = pi7Var;
                        wdgVar.a().h();
                        pi7 pi7VarA = wdgVar.a();
                        if (pi7VarA.u != zdgVar2) {
                            pi7VarA.u = zdgVar2;
                            pi7VarA.j(false);
                            ci7.Z(pi7VarA.q, false, 7);
                        }
                        break;
                    case 1:
                        wdgVar.a().t = (l13) obj2;
                        break;
                    default:
                        pi7 pi7VarA2 = wdgVar.a();
                        ((ci7) obj).g0(new mi7(pi7VarA2, (ut5) obj2, pi7VarA2.H));
                        break;
                }
                return woiVar;
            }
        };
        final byte b2 = 1;
        this.d = new ut5(this) { // from class: tdg
            public final /* synthetic */ wdg t;

            {
                this.t = this;
            }

            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                byte b3 = b2;
                woi woiVar = woi.a;
                wdg wdgVar = this.t;
                switch (b3) {
                    case 0:
                        zdg zdgVar2 = wdgVar.a;
                        ci7 ci7Var = (ci7) obj;
                        pi7 pi7Var = ci7Var.a0;
                        if (pi7Var == null) {
                            pi7Var = new pi7(ci7Var, zdgVar2);
                            ci7Var.a0 = pi7Var;
                        }
                        wdgVar.b = pi7Var;
                        wdgVar.a().h();
                        pi7 pi7VarA = wdgVar.a();
                        if (pi7VarA.u != zdgVar2) {
                            pi7VarA.u = zdgVar2;
                            pi7VarA.j(false);
                            ci7.Z(pi7VarA.q, false, 7);
                        }
                        break;
                    case 1:
                        wdgVar.a().t = (l13) obj2;
                        break;
                    default:
                        pi7 pi7VarA2 = wdgVar.a();
                        ((ci7) obj).g0(new mi7(pi7VarA2, (ut5) obj2, pi7VarA2.H));
                        break;
                }
                return woiVar;
            }
        };
        final byte b3 = 2;
        this.e = new ut5(this) { // from class: tdg
            public final /* synthetic */ wdg t;

            {
                this.t = this;
            }

            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                byte b4 = b3;
                woi woiVar = woi.a;
                wdg wdgVar = this.t;
                switch (b4) {
                    case 0:
                        zdg zdgVar2 = wdgVar.a;
                        ci7 ci7Var = (ci7) obj;
                        pi7 pi7Var = ci7Var.a0;
                        if (pi7Var == null) {
                            pi7Var = new pi7(ci7Var, zdgVar2);
                            ci7Var.a0 = pi7Var;
                        }
                        wdgVar.b = pi7Var;
                        wdgVar.a().h();
                        pi7 pi7VarA = wdgVar.a();
                        if (pi7VarA.u != zdgVar2) {
                            pi7VarA.u = zdgVar2;
                            pi7VarA.j(false);
                            ci7.Z(pi7VarA.q, false, 7);
                        }
                        break;
                    case 1:
                        wdgVar.a().t = (l13) obj2;
                        break;
                    default:
                        pi7 pi7VarA2 = wdgVar.a();
                        ((ci7) obj).g0(new mi7(pi7VarA2, (ut5) obj2, pi7VarA2.H));
                        break;
                }
                return woiVar;
            }
        };
    }

    public final pi7 a() {
        pi7 pi7Var = this.b;
        if (pi7Var != null) {
            return pi7Var;
        }
        ds.i("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
