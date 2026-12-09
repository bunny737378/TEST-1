package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o73 {
    public final List a;
    public final b3b b;

    public o73(List list, b3b b3bVar) {
        this.a = list;
        this.b = b3bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o73)) {
            return false;
        }
        o73 o73Var = (o73) obj;
        return this.a.equals(o73Var.a) && e77.i(this.b, o73Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b3b b3bVar = this.b;
        return iHashCode + (b3bVar == null ? 0 : b3bVar.hashCode());
    }

    public final String toString() {
        return "ContentPage(items=" + this.a + ", pagination=" + this.b + ")";
    }
}
