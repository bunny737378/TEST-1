package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xk4 implements id7 {
    public static final xk4 a = new xk4();
    public static final crb b = new crb("kotlin.time.Duration", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        xw2 xw2Var = uk4.t;
        String strU = jv3Var.u();
        strU.getClass();
        try {
            long jO = bki.O(strU);
            if (jO == uk4.w) {
                throw new IllegalStateException("invariant failed");
            }
            return new uk4(jO);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(lra.p("Invalid ISO duration string format: '", strU, "'."), e);
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        long j = ((uk4) obj).q;
        xw2 xw2Var = uk4.t;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long jK = j < 0 ? uk4.k(j) : j;
        long jI = uk4.i(jK, yk4.HOURS);
        boolean z = false;
        int i = uk4.g(jK) ? 0 : (int) (uk4.i(jK, yk4.MINUTES) % 60);
        int i2 = uk4.g(jK) ? 0 : (int) (uk4.i(jK, yk4.SECONDS) % 60);
        int iF = uk4.f(jK);
        if (uk4.g(j)) {
            jI = 9999999999999L;
        }
        boolean z2 = jI != 0;
        boolean z3 = (i2 == 0 && iF == 0) ? false : true;
        if (i != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jI);
            sb.append('H');
        }
        if (z) {
            sb.append(i);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            uk4.b(sb, i2, iF, 9, "S", true);
        }
        yp4Var.D(sb.toString());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
