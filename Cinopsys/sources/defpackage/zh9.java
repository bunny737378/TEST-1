package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class zh9 {
    public static final Logger d = Logger.getLogger(zh9.class.getName());
    public final be9 a;
    public final zh9 b;
    public final zh9 c;

    public zh9(be9 be9Var, hp6 hp6Var) {
        be9Var.getClass();
        this.a = be9Var;
        this.b = hp6Var.o;
        this.c = hp6Var.n;
        hp6Var.o = this;
        hp6Var.n = this;
    }

    public final boolean a() {
        zh9 zh9Var = this.b;
        boolean z = zh9Var != null && zh9Var.a();
        if (z) {
            try {
                this.a.d();
                return z;
            } catch (IOException e) {
                d.log(Level.WARNING, "exception thrown while calling server callback", (Throwable) e);
            }
        }
        return z;
    }

    public final boolean b(hp6 hp6Var, wp6 wp6Var, boolean z) {
        zh9 zh9Var = this.c;
        boolean z2 = zh9Var != null && zh9Var.b(hp6Var, wp6Var, z);
        if (z2 && z && wp6Var.f / 100 == 5) {
            try {
                this.a.d();
                return z2;
            } catch (IOException e) {
                d.log(Level.WARNING, "exception thrown while calling server callback", (Throwable) e);
            }
        }
        return z2;
    }
}
