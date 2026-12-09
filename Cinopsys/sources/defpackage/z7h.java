package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z7h implements wb3 {
    public final Object q;
    public final ThreadLocal t;
    public final b8h u;

    public z7h(Object obj, ThreadLocal threadLocal) {
        this.q = obj;
        this.t = threadLocal;
        this.u = new b8h(threadLocal);
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        return this.u.equals(xb3Var) ? ip4.q : this;
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        if (this.u.equals(xb3Var)) {
            return this;
        }
        return null;
    }

    public final void a(Object obj) {
        this.t.set(obj);
    }

    public final Object b() {
        ThreadLocal threadLocal = this.t;
        Object obj = threadLocal.get();
        threadLocal.set(this.q);
        return obj;
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return this.u;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.q + ", threadLocal = " + this.t + ')';
    }
}
