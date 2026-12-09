package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mw implements gmb {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public mw(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!mw.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((mw) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return tb2.k(this.b, "AndroidPointerIcon(type=", ")");
    }
}
