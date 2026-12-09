package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j39 implements id7 {
    public static final j39 a = new j39();
    public static final crb b = zsk.e("MdblistRating", zqb.H);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Double.valueOf(jv3Var.F());
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue % 1.0d == 0.0d) {
            yp4Var.y((int) dDoubleValue);
        } else {
            yp4Var.h(dDoubleValue);
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
