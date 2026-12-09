package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ab5 implements zv6 {
    public final p6b q;
    public final mb5 t;
    public final String u;
    public final AutoCloseable v;
    public final Object w = new Object();
    public boolean x;
    public qyc y;

    public ab5(p6b p6bVar, mb5 mb5Var, String str, AutoCloseable autoCloseable) {
        this.q = p6bVar;
        this.t = mb5Var;
        this.u = str;
        this.v = autoCloseable;
    }

    @Override // defpackage.zv6
    public final p6b Q() {
        p6b p6bVar;
        synchronized (this.w) {
            if (this.x) {
                throw new IllegalStateException("closed");
            }
            p6bVar = this.q;
        }
        return p6bVar;
    }

    @Override // defpackage.zv6
    public final wp1 Y() {
        qyc qycVarM;
        synchronized (this.w) {
            if (this.x) {
                throw new IllegalStateException("closed");
            }
            qycVarM = this.y;
            if (qycVarM == null) {
                qycVarM = bn1.m(this.t.E(this.q));
                this.y = qycVarM;
            }
        }
        return qycVarM;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.AutoCloseable
    public final void close() {
        AutoCloseable autoCloseable;
        synchronized (this.w) {
            this.x = true;
            qyc qycVar = this.y;
            if (qycVar != null) {
                try {
                    qycVar.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                autoCloseable = this.v;
                if (autoCloseable != null) {
                    try {
                        cg5.z(autoCloseable);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
            } else {
                autoCloseable = this.v;
                if (autoCloseable != null) {
                    cg5.z(autoCloseable);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.zv6
    public final mb5 getFileSystem() {
        return this.t;
    }

    @Override // defpackage.zv6
    public final as4 x() {
        return null;
    }
}
