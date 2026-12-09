package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ojk implements e50 {
    public static final ojk u;
    public final boolean q;
    public final String t;

    static {
        iik iikVar = new iik();
        iikVar.q = Boolean.FALSE;
        u = new ojk(iikVar);
    }

    public ojk(iik iikVar) {
        this.q = ((Boolean) iikVar.q).booleanValue();
        this.t = (String) iikVar.t;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ojk)) {
            return false;
        }
        ojk ojkVar = (ojk) obj;
        return this.q == ojkVar.q && Objects.equals(this.t, ojkVar.t);
    }

    public final int hashCode() {
        return Objects.hash(null, Boolean.valueOf(this.q), this.t);
    }
}
