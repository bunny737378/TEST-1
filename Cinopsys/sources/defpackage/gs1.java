package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gs1 implements ls1 {
    public final Throwable b;

    public gs1(Throwable th) {
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gs1) && e77.i(this.b, ((gs1) obj).b);
    }

    public final int hashCode() {
        Throwable th = this.b;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        return "Closed(cause=" + this.b + ')';
    }
}
