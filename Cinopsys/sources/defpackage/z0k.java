package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z0k {
    public final String a;
    public final List b;

    public z0k(String str, List list) {
        str.getClass();
        this.a = str;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0k)) {
            return false;
        }
        z0k z0kVar = (z0k) obj;
        return e77.i(this.a, z0kVar.a) && this.b.equals(z0kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Tree(showBackendId=" + this.a + ", seasons=" + this.b + ")";
    }
}
