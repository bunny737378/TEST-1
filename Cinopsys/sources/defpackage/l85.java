package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l85 implements m85 {
    public final List a;
    public final boolean b;

    public l85(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l85)) {
            return false;
        }
        l85 l85Var = (l85) obj;
        return this.a.equals(l85Var.a) && this.b == l85Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(items=" + this.a + ", hasMore=" + this.b + ")";
    }
}
