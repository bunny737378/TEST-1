package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r38 {
    public static h67 a(long j, Object obj) {
        h67 h67Var = (h67) dqi.j(j, obj);
        if (((z2) h67Var).q) {
            return h67Var;
        }
        int size = h67Var.size();
        h67 h67VarC = h67Var.c(size == 0 ? 10 : size << 1);
        dqi.q(obj, j, h67VarC);
        return h67VarC;
    }
}
