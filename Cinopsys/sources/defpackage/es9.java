package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class es9 {
    public final ea8 a;
    public final ea8 b;
    public final Map c;

    public es9(ea8 ea8Var, ea8 ea8Var2, Map map) {
        ea8Var.getClass();
        ea8Var2.getClass();
        this.a = ea8Var;
        this.b = ea8Var2;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es9)) {
            return false;
        }
        es9 es9Var = (es9) obj;
        return e77.i(this.a, es9Var.a) && e77.i(this.b, es9Var.b) && this.c.equals(es9Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.q.hashCode() + (this.a.q.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "MonthFacts(first=" + this.a + ", today=" + this.b + ", days=" + this.c + ")";
    }
}
