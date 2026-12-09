package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pe implements id7 {
    public static final pe a = new pe();
    public static final i9e b = te.Companion.serializer().e();

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        mr1 br1Var;
        te teVar = (te) jv3Var.e(te.Companion.serializer());
        switch (se.a[teVar.a.ordinal()]) {
            case 1:
                return tq1.INSTANCE;
            case 2:
                return sq1.INSTANCE;
            case 3:
                return nq1.INSTANCE;
            case 4:
                return uq1.INSTANCE;
            case 5:
                return lq1.INSTANCE;
            case 6:
                ysi ysiVar = teVar.c;
                p14 p14Var = teVar.b;
                switch (p14Var == null ? -1 : se.b[p14Var.ordinal()]) {
                    case -1:
                        ds.r("`destination` cannot be null when `action` is `navigate_to`.");
                        return null;
                    case 0:
                    default:
                        qp3.c();
                        return null;
                    case 1:
                        br1Var = yq1.INSTANCE;
                        break;
                    case 2:
                        if (ysiVar == null) {
                            ds.r("`url` cannot be null when `destination` is `privacy_policy`.");
                            return null;
                        }
                        br1Var = new br1(ysiVar.a, ysiVar.b);
                        break;
                        break;
                    case 3:
                        if (ysiVar == null) {
                            ds.r("`url` cannot be null when `destination` is `terms`.");
                            return null;
                        }
                        br1Var = new hr1(ysiVar.a, ysiVar.b);
                        break;
                        break;
                    case 4:
                        if (ysiVar == null) {
                            ds.r("`url` cannot be null when `destination` is `url`.");
                            return null;
                        }
                        br1Var = new lr1(ysiVar.a, ysiVar.b);
                        break;
                        break;
                    case 5:
                        br1Var = teVar.d;
                        if (br1Var == null) {
                            br1Var = new er1();
                        }
                        break;
                    case 6:
                        br1Var = ir1.INSTANCE;
                        break;
                }
                return new qq1(br1Var);
            default:
                qp3.c();
                return null;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vq1 vq1Var = (vq1) obj;
        vq1Var.getClass();
        yp4Var.g(te.Companion.serializer(), new te(vq1Var));
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
