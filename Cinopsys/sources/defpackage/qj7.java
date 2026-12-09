package defpackage;

import java.io.FileInputStream;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class qj7 implements q9e {
    public static final qj7 q = new qj7();
    public static final jj7 t;

    static {
        jj7 jj7VarO = jj7.o();
        jj7VarO.getClass();
        t = jj7VarO;
    }

    @Override // defpackage.q9e
    public final Object d() {
        return t;
    }

    @Override // defpackage.q9e
    public final void f(Object obj, eoi eoiVar) {
        jj7 jj7Var = (jj7) obj;
        jj7Var.getClass();
        int iA = jj7Var.a(null);
        Logger logger = mj2.b;
        if (iA > 4096) {
            iA = 4096;
        }
        lj2 lj2Var = new lj2(eoiVar, iA);
        jj7Var.l(lj2Var);
        if (lj2Var.f > 0) {
            lj2Var.D();
        }
    }

    @Override // defpackage.q9e
    public final Object h(FileInputStream fileInputStream) throws rc3 {
        try {
            return jj7.r(fileInputStream);
        } catch (n87 e) {
            throw new rc3("Cannot read proto.", e);
        }
    }
}
