package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class acd implements Serializable {
    public final Throwable q;

    public acd(Throwable th) {
        th.getClass();
        this.q = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof acd) {
            return e77.i(this.q, ((acd) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.q + ')';
    }
}
