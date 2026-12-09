package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class irb {
    public final k60 a;
    public final fy1 b;

    public irb(k60 k60Var, fy1 fy1Var) {
        k60Var.getClass();
        this.a = k60Var;
        this.b = fy1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof irb) {
            irb irbVar = (irb) obj;
            return this.a == irbVar.a && this.b == irbVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Waiter(priority=" + this.a + ", continuation=" + this.b + ")";
    }
}
