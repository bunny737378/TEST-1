package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v5a {
    public final Object a;
    public final Object b;
    public final Map c;
    public final cz2 d;

    public v5a(Object obj, Object obj2, Map map, cz2 cz2Var) {
        this.a = obj;
        this.b = obj2;
        this.c = map;
        this.d = cz2Var;
    }

    public final void a(int i, uu5 uu5Var) {
        int i2;
        uu5Var.k0(295512821);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            this.d.g(this.a, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jj3(this, i, (byte) 3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v5a.class != obj.getClass()) {
            return false;
        }
        v5a v5aVar = (v5a) obj;
        return e77.i(this.a, v5aVar.a) && e77.i(this.b, v5aVar.b) && e77.i(this.c, v5aVar.c) && this.d == v5aVar.d;
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavEntry(key=" + this.a + ", contentKey=" + this.b + ", metadata=" + this.c + ", content=" + this.d + ")";
    }

    public v5a(v5a v5aVar, cz2 cz2Var) {
        this(v5aVar.a, v5aVar.b, v5aVar.c, cz2Var);
    }
}
