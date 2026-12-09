package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public interface vx5 {
    Object a(ut5 ut5Var, Object obj);

    boolean b(gt5 gt5Var);

    boolean c(et6 et6Var);

    default vx5 d(vx5 vx5Var) {
        return vx5Var == tx5.a ? this : new po2(this, vx5Var);
    }
}
