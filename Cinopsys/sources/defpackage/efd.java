package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class efd {
    public final b40 a;
    public final Map b;

    public efd(b40 b40Var, Map map) {
        this.a = b40Var;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efd)) {
            return false;
        }
        efd efdVar = (efd) obj;
        return this.a.equals(efdVar.a) && this.b.equals(efdVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
