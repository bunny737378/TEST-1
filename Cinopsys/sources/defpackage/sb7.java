package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sb7 implements id7 {
    public static final sb7 a = new sb7();
    public static final rb7 b = rb7.b;

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        e9e.e(jv3Var);
        return new pb7((Map) rn3.k(ocg.a, ab7.a).c(jv3Var));
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        pb7 pb7Var = (pb7) obj;
        pb7Var.getClass();
        e9e.f(yp4Var);
        rn3.k(ocg.a, ab7.a).d(yp4Var, pb7Var);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
