package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface dxi {
    boolean b();

    long d(j30 j30Var, j30 j30Var2, j30 j30Var3);

    j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3);

    j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3);

    default j30 l(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return h(d(j30Var, j30Var2, j30Var3), j30Var, j30Var2, j30Var3);
    }
}
