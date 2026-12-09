package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ne4 implements jgc, zj7 {
    public jgc q;
    public volatile Object t;

    public ne4(jgc jgcVar) {
        jgcVar.getClass();
        this.q = jgcVar;
        this.t = e77.a;
    }

    public static final ne4 c(jgc jgcVar) {
        return jgcVar instanceof ne4 ? (ne4) jgcVar : new ne4(jgcVar);
    }

    @Override // defpackage.zj7
    public final boolean a() {
        return this.t != e77.a;
    }

    @Override // defpackage.et5
    public final Object b() {
        return getValue();
    }

    @Override // defpackage.zj7
    public final Object getValue() {
        Object objB;
        Object obj = this.t;
        Object obj2 = e77.a;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            objB = this.t;
            if (objB == obj2) {
                jgc jgcVar = this.q;
                jgcVar.getClass();
                objB = jgcVar.b();
                Object obj3 = this.t;
                if (obj3 != obj2 && obj3 != objB) {
                    throw new IllegalStateException(("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objB + ". This is likely due to a circular dependency.").toString());
                }
                this.t = objB;
                this.q = null;
            }
        }
        return objB;
    }

    public final String toString() {
        return a() ? bjb.m(this.t, "DoubleCheck(value=", ")") : "DoubleCheck(value=<not initialized>)";
    }
}
