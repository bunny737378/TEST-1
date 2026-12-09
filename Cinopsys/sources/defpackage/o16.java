package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface o16 {
    public static final n16 f = n16.q;

    default o16 a(gt5 gt5Var) {
        zk4 zk4Var = p16.a;
        wy4 wy4Var = new wy4(gt5Var);
        n16 n16Var = f;
        if (this == n16Var) {
            return wy4Var;
        }
        if (wy4Var == n16Var) {
            return this;
        }
        return new qo2(ql2.f1(this instanceof qo2 ? ((qo2) this).q : bn1.N(this), bn1.N(wy4Var)));
    }
}
