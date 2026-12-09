package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface gu5 extends rg5 {
    static /* synthetic */ rg5 c(gu5 gu5Var, yb3 yb3Var, int i, hp1 hp1Var, int i2) {
        if ((i2 & 1) != 0) {
            yb3Var = ip4.q;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            hp1Var = hp1.q;
        }
        return gu5Var.b(yb3Var, i, hp1Var);
    }

    rg5 b(yb3 yb3Var, int i, hp1 hp1Var);
}
