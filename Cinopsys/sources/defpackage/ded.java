package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ded {
    public final List a;
    public final float b;
    public final po5 c;
    public final double d;
    public final boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public ded(List list, float f, po5 po5Var, double d, int i) {
        po5Var.getClass();
        this.a = list;
        this.b = f;
        this.c = po5Var;
        this.d = d;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ded)) {
            return false;
        }
        ded dedVar = (ded) obj;
        return e77.i(this.a, dedVar.a) && Float.compare(this.b, dedVar.b) == 0 && e77.i(this.c, dedVar.c) && Double.compare(this.d, dedVar.d) == 0 && this.e == dedVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e ? 1 : 0) + ((Double.hashCode(this.d) + ((fk2.b(this.b, this.a.hashCode() * 31, 31) + this.c.q) * 31)) * 31);
    }

    public final String toString() {
        return "ReviewType(sizes=" + this.a + ", line=" + this.b + ", weight=" + this.c + ", tracking=" + this.d + ", cutIndex=" + (this.e ? 1 : 0) + ")";
    }
}
