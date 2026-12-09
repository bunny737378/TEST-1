package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface sr9 {
    default sr9 K(sr9 sr9Var) {
        return sr9Var == pr9.q ? this : new ro2(this, sr9Var);
    }

    Object a(ut5 ut5Var, Object obj);

    boolean f(gt5 gt5Var);
}
