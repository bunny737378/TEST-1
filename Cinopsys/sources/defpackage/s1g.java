package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s1g implements zv6 {
    public final mb5 q;
    public final as4 t;
    public final Object u = new Object();
    public boolean v;
    public final wp1 w;

    public s1g(wp1 wp1Var, mb5 mb5Var, as4 as4Var) {
        this.q = mb5Var;
        this.t = as4Var;
        this.w = wp1Var;
    }

    @Override // defpackage.zv6
    public final p6b Q() {
        synchronized (this.u) {
            if (this.v) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // defpackage.zv6
    public final wp1 Y() {
        wp1 wp1Var;
        synchronized (this.u) {
            if (this.v) {
                throw new IllegalStateException("closed");
            }
            wp1Var = this.w;
            if (wp1Var == null) {
                throw null;
            }
        }
        return wp1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.u) {
            try {
                this.v = true;
                wp1 wp1Var = this.w;
                if (wp1Var != null) {
                    try {
                        wp1Var.close();
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zv6
    public final mb5 getFileSystem() {
        return this.q;
    }

    @Override // defpackage.zv6
    public final as4 x() {
        return this.t;
    }
}
