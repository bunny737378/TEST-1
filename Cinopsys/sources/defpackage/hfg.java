package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class hfg implements ff8 {
    public final String q;
    public volatile ff8 t;
    public Boolean u;
    public Method v;
    public nz4 w;
    public final LinkedBlockingQueue x;
    public final boolean y;

    public hfg(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.q = str;
        this.x = linkedBlockingQueue;
        this.y = z;
    }

    @Override // defpackage.ff8
    public final boolean a() {
        return k().a();
    }

    @Override // defpackage.ff8
    public final boolean b() {
        return k().b();
    }

    @Override // defpackage.ff8
    public final boolean c() {
        return k().c();
    }

    @Override // defpackage.ff8
    public final boolean d() {
        return k().d();
    }

    @Override // defpackage.ff8
    public final boolean e() {
        return k().e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hfg.class == obj.getClass() && this.q.equals(((hfg) obj).q);
    }

    @Override // defpackage.ff8
    public final void f(String str, Throwable th) {
        k().f(str, th);
    }

    @Override // defpackage.ff8
    public final void g(String str, Throwable th) {
        k().g(str, th);
    }

    @Override // defpackage.ff8
    public final void h(String str) {
        k().h(str);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // defpackage.ff8
    public final void i(String str) {
        k().i(str);
    }

    @Override // defpackage.ff8
    public final boolean j(int i) {
        return k().j(i);
    }

    public final ff8 k() {
        if (this.t != null) {
            return this.t;
        }
        if (this.y) {
            return h5a.q;
        }
        nz4 nz4Var = this.w;
        if (nz4Var != null) {
            return nz4Var;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.x;
        nz4 nz4Var2 = new nz4();
        nz4Var2.q = this;
        nz4Var2.t = linkedBlockingQueue;
        this.w = nz4Var2;
        return nz4Var2;
    }

    public final String l() {
        return this.q;
    }

    public final boolean m() {
        Boolean bool;
        Boolean bool2 = this.u;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            this.v = this.t.getClass().getMethod("log", jfg.class);
            bool = Boolean.TRUE;
            this.u = bool;
        } catch (NoSuchMethodException unused) {
            bool = Boolean.FALSE;
            this.u = bool;
        }
        return bool.booleanValue();
    }

    public final boolean n() {
        return this.t instanceof h5a;
    }

    public final boolean o() {
        return this.t == null;
    }

    public final void p(jfg jfgVar) {
        if (m()) {
            try {
                this.v.invoke(this.t, jfgVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public final void q(ff8 ff8Var) {
        this.t = ff8Var;
    }
}
