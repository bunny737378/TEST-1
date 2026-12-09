package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class dcd implements Serializable {
    public final Object q;

    public /* synthetic */ dcd(Object obj) {
        this.q = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof acd) {
            return ((acd) obj).q;
        }
        return null;
    }

    public static final boolean b(Serializable serializable) {
        return !(serializable instanceof acd);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dcd) {
            return e77.i(this.q, ((dcd) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.q;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.q;
        if (obj instanceof acd) {
            return ((acd) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
