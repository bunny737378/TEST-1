package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b8h implements xb3 {
    public final ThreadLocal q;

    public b8h(ThreadLocal threadLocal) {
        this.q = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b8h) && e77.i(this.q, ((b8h) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.q + ')';
    }
}
