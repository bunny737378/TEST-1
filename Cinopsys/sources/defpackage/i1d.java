package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i1d implements xb3 {
    public final t4a q;

    public i1d(t4a t4aVar) {
        t4aVar.getClass();
        this.q = t4aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i1d) && e77.i(this.q, ((i1d) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "ReentrantMutexContextKey(mutex=" + this.q + ")";
    }
}
