package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pra implements qra {
    public final r2 a;

    public /* synthetic */ pra(r2 r2Var) {
        this.a = r2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r2 a(nra... nraVarArr) {
        pw7 pw7Var = new pw7(nraVarArr.length);
        List listAsList = Arrays.asList(nraVarArr);
        listAsList.getClass();
        pw7Var.addAll(listAsList);
        pw7 pw7VarN = bn1.n(pw7Var);
        if (pw7VarN.b() < 2) {
            ds.i("points must contain at least two values");
            return null;
        }
        int iB = pw7VarN.b();
        for (int i = 1; i < iB; i++) {
            if (cf4.b(((nra) pw7VarN.get(i)).a, ((nra) pw7VarN.get(i - 1)).a) <= 0) {
                ds.i("points shortest dimensions must be strictly increasing");
                return null;
            }
        }
        return pw7VarN;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pra) {
            return this.a.equals(((pra) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Responsive(points=" + this.a + ")";
    }
}
