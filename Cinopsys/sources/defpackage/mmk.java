package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mmk implements wnk {
    public static final Object u = new Object();
    public volatile wnk q;
    public volatile Object t;

    public static wnk b(wnk wnkVar) {
        if (wnkVar instanceof mmk) {
            return wnkVar;
        }
        mmk mmkVar = new mmk();
        mmkVar.t = u;
        mmkVar.q = wnkVar;
        return mmkVar;
    }

    @Override // defpackage.wnk
    public final Object a() {
        Object objA;
        Object obj = this.t;
        Object obj2 = u;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            objA = this.t;
            if (objA == obj2) {
                objA = this.q.a();
                Object obj3 = this.t;
                if (obj3 != obj2 && obj3 != objA) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                }
                this.t = objA;
                this.q = null;
            }
        }
        return objA;
    }
}
