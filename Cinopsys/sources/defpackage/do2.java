package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class do2 {
    public static final do2 a = new do2();

    public final sr9 a(sr9 sr9Var, pg1 pg1Var) {
        return sr9Var.K(new tk6(pg1Var));
    }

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
