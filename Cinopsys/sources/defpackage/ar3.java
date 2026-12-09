package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ar3 implements id7 {
    public static final ar3 a = new ar3();
    public static final crb b = zsk.e("kotlinx.datetime.DatePeriod/ISO", zqb.M);

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zq3 zq3Var = (zq3) obj;
        zq3Var.getClass();
        yp4Var.D(zq3Var.toString());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }

    @Override // defpackage.id7
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zq3 c(jv3 jv3Var) {
        qt3 qt3Var = rt3.Companion;
        String strU = jv3Var.u();
        qt3Var.getClass();
        rt3 rt3VarA = qt3.a(strU);
        if (rt3VarA instanceof zq3) {
            return (zq3) rt3VarA;
        }
        throw new o9e(rt3VarA + " is not a date-based period");
    }
}
