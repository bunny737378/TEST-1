package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class wfg implements vfg, Serializable {
    public final transient Object q = new Object();
    public final vfg t;
    public volatile transient boolean u;
    public transient Object v;

    public wfg(vfg vfgVar) {
        vfgVar.getClass();
        this.t = vfgVar;
    }

    @Override // defpackage.vfg
    public final Object get() {
        if (!this.u) {
            synchronized (this.q) {
                if (!this.u) {
                    Object obj = this.t.get();
                    this.v = obj;
                    this.u = true;
                    return obj;
                }
            }
        }
        return this.v;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.u) {
            obj = "<supplier that returned " + this.v + ">";
        } else {
            obj = this.t;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
