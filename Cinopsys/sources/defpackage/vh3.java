package defpackage;

import java.io.Closeable;
import java.util.logging.Level;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class vh3 implements Closeable {
    public final /* synthetic */ byte q;
    public final Object t;

    public vh3(c2g c2gVar) {
        this.q = (byte) 0;
        vjk vjkVarA = w93.a();
        w93.b.getClass();
        t93 t93Var = (t93) vjkVarA.q;
        ae0 ae0Var = fa3.a;
        xuh.q("context", t93Var);
        ae0 ae0Var2 = fa3.a;
        vcb vcbVar = t93Var.a;
        t93 t93Var2 = new t93(t93Var, vcbVar == null ? new tcb(ae0Var2, c2gVar, (byte) 1) : vcbVar.a(ae0Var2, c2gVar, ae0Var2.hashCode(), 0));
        ((y7h) r93.a).getClass();
        ThreadLocal threadLocal = y7h.b;
        t93 t93Var3 = (t93) threadLocal.get();
        t93Var3 = t93Var3 == null ? t93.d : t93Var3;
        threadLocal.set(t93Var2);
        this.t = new vjk(t93Var3 == null ? t93.d : t93Var3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                t93 t93Var = (t93) w93.a().q;
                t93 t93Var2 = (t93) ((vjk) obj).q;
                t93Var.getClass();
                if (t93Var2 == null) {
                    vbd.s("toAttach");
                } else {
                    ((y7h) r93.a).getClass();
                    ThreadLocal threadLocal = y7h.b;
                    t93 t93Var3 = (t93) threadLocal.get();
                    if (t93Var3 == null) {
                        t93Var3 = t93.d;
                    }
                    if (t93Var3 != t93Var) {
                        y7h.a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
                    }
                    if (t93Var2 == t93.d) {
                        threadLocal.set(null);
                    } else {
                        threadLocal.set(t93Var2);
                    }
                }
                break;
            default:
                ((Inflater) obj).end();
                break;
        }
    }

    public vh3() {
        this.q = (byte) 1;
        this.t = new Inflater(true);
    }
}
