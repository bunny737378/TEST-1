package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m48 {
    public final List a;
    public final b3b b;

    public m48(List list, b3b b3bVar) {
        list.getClass();
        this.a = list;
        this.b = b3bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m48)) {
            return false;
        }
        m48 m48Var = (m48) obj;
        return e77.i(this.a, m48Var.a) && this.b.equals(m48Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ListItemsResult(items=" + this.a + ", pagination=" + this.b + ")";
    }
}
