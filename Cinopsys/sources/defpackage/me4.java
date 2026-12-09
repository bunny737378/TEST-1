package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class me4 implements kgc {
    public static final Object u = new Object();
    public volatile lb5 q;
    public volatile Object t;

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
