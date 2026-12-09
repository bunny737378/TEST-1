package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class m32 {
    public static final m32 c = new m32(ql2.D1(new ArrayList()), null);
    public final Set a;
    public final bf3 b;

    public m32(Set set, bf3 bf3Var) {
        this.a = set;
        this.b = bf3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m32)) {
            return false;
        }
        m32 m32Var = (m32) obj;
        return m32Var.a.equals(this.a) && e77.i(m32Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        bf3 bf3Var = this.b;
        return iHashCode + (bf3Var != null ? bf3Var.hashCode() : 0);
    }
}
