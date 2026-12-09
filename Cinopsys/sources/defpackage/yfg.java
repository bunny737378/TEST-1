package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class yfg implements vfg, Serializable {
    public final Object q;

    public yfg(Object obj) {
        this.q = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yfg) {
            return k2a.z(this.q, ((yfg) obj).q);
        }
        return false;
    }

    @Override // defpackage.vfg
    public final Object get() {
        return this.q;
    }

    public final int hashCode() {
        return k2a.J(this.q);
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.q + ")";
    }
}
