package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aid implements yhd {
    public static final aid a = new aid();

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

    public final sr9 c() {
        return new rbk(ym.a);
    }
}
