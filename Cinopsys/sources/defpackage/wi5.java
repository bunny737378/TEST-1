package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wi5 implements yhd {
    public static final wi5 a = new wi5();

    @Override // defpackage.yhd
    public final sr9 b(float f, sr9 sr9Var, boolean z) {
        if (f <= 0.0d) {
            h17.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return sr9Var.K(new xj7(f, z));
    }
}
