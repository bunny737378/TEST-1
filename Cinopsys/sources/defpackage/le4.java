package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class le4 implements igc {
    public static final Object u = new Object();
    public volatile igc q;
    public volatile Object t;

    public static igc a(igc igcVar) {
        if (igcVar instanceof le4) {
            return igcVar;
        }
        le4 le4Var = new le4();
        le4Var.t = u;
        le4Var.q = igcVar;
        return le4Var;
    }

    @Override // defpackage.kgc
    public final Object get() {
        Object obj;
        Object obj2 = this.t;
        Object obj3 = u;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.t;
            if (obj == obj3) {
                obj = this.q.get();
                Object obj4 = this.t;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.t = obj;
                this.q = null;
            }
        }
        return obj;
    }
}
