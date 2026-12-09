package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface vg8 {
    default long a(dh7 dh7Var, dh7 dh7Var2, boolean z) {
        dh7 dh7VarC = c(dh7Var);
        dh7 dh7VarC2 = c(dh7Var2);
        if (dh7VarC instanceof rg8) {
            return ((rg8) dh7VarC).c0(dh7VarC2, 0L, z);
        }
        return dh7VarC2 instanceof rg8 ? ((rg8) dh7VarC2).c0(dh7VarC, 0L, z) ^ (-9223372034707292160L) : dh7VarC.c0(dh7VarC, 0L, z);
    }

    dh7 c(dh7 dh7Var);

    dh7 d(kib kibVar);
}
