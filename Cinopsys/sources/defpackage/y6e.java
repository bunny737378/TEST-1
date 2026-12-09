package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y6e {
    public final x6e a;
    public final x6e b;
    public final boolean c;

    public y6e(x6e x6eVar, x6e x6eVar2, boolean z) {
        this.a = x6eVar;
        this.b = x6eVar2;
        this.c = z;
    }

    public static y6e a(y6e y6eVar, x6e x6eVar, x6e x6eVar2, boolean z, int i) {
        if ((i & 1) != 0) {
            x6eVar = y6eVar.a;
        }
        if ((i & 2) != 0) {
            x6eVar2 = y6eVar.b;
        }
        y6eVar.getClass();
        return new y6e(x6eVar, x6eVar2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6e)) {
            return false;
        }
        y6e y6eVar = (y6e) obj;
        return e77.i(this.a, y6eVar.a) && e77.i(this.b, y6eVar.b) && this.c == y6eVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", handlesCrossed=");
        return lra.r(sb, this.c, ")");
    }
}
