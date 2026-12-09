package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lj8 {
    public static ij8 a(Object obj, Object obj2) {
        ij8 ij8VarC = (ij8) obj;
        ij8 ij8Var = (ij8) obj2;
        if (!ij8Var.isEmpty()) {
            if (!ij8VarC.q) {
                ij8VarC = ij8VarC.c();
            }
            ij8VarC.b();
            if (!ij8Var.isEmpty()) {
                ij8VarC.putAll(ij8Var);
            }
        }
        return ij8VarC;
    }
}
