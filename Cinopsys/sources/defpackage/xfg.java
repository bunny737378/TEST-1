package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xfg implements vfg {
    public static final vbd v = new vbd((byte) 12);
    public final Object q = new Object();
    public volatile vfg t;
    public Object u;

    public xfg(vfg vfgVar) {
        vfgVar.getClass();
        this.t = vfgVar;
    }

    @Override // defpackage.vfg
    public final Object get() {
        vfg vfgVar = this.t;
        vbd vbdVar = v;
        if (vfgVar != vbdVar) {
            synchronized (this.q) {
                if (this.t != vbdVar) {
                    Object obj = this.t.get();
                    this.u = obj;
                    this.t = vbdVar;
                    return obj;
                }
            }
        }
        return this.u;
    }

    public final String toString() {
        Object obj = this.t;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == v) {
            obj = "<supplier that returned " + this.u + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
