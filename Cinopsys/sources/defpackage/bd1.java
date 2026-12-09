package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class bd1 implements ja3, kc3, Serializable {
    public final ja3 q;

    public bd1(ja3 ja3Var) {
        this.q = ja3Var;
    }

    @Override // defpackage.kc3
    public kc3 e() {
        ja3 ja3Var = this.q;
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.ja3
    public final void f(Object obj) {
        ?? r2 = this;
        while (true) {
            bd1 bd1Var = (bd1) r2;
            ja3 ja3Var = bd1Var.q;
            ja3Var.getClass();
            try {
                obj = bd1Var.x(obj);
                if (obj == jc3.q) {
                    return;
                }
            } catch (Throwable th) {
                obj = new acd(th);
            }
            bd1Var.y();
            if (!(ja3Var instanceof bd1)) {
                ja3Var.f(obj);
                return;
            }
            r2 = ja3Var;
        }
    }

    public ja3 t(ja3 ja3Var) {
        uv2 uv2Var = ul8.a;
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objW = w();
        if (objW == null) {
            objW = getClass().getName();
        }
        sb.append(objW);
        return sb.toString();
    }

    public ja3 v(ja3 ja3Var, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement w() {
        return hz1.i0(this);
    }

    public Object x(Object obj) {
        d26.N(obj);
        return obj;
    }

    public void y() {
    }
}
