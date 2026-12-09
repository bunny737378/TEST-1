package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sd1 implements gad {
    public final u97 q;

    public final boolean equals(Object obj) {
        if (obj instanceof sd1) {
            return this.q.equals(((sd1) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "BaseRequestDelegate(job=" + this.q + ")";
    }
}
