package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z2b {
    public final Object a;
    public final b3b b;

    public z2b(Object obj, b3b b3bVar) {
        b3bVar.getClass();
        this.a = obj;
        this.b = b3bVar;
    }

    public static z2b a(z2b z2bVar, List list) {
        b3b b3bVar = z2bVar.b;
        z2bVar.getClass();
        b3bVar.getClass();
        return new z2b(list, b3bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2b)) {
            return false;
        }
        z2b z2bVar = (z2b) obj;
        return e77.i(this.a, z2bVar.a) && e77.i(this.b, z2bVar.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "PaginatedResult(data=" + this.a + ", pagination=" + this.b + ")";
    }
}
