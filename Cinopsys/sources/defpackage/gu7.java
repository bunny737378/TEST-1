package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gu7 {
    public final cu7 a;
    public final Integer b;
    public final int c;
    public final uja d;

    public gu7(cu7 cu7Var, Integer num, int i, uja ujaVar) {
        this.a = cu7Var;
        this.b = num;
        this.c = i;
        this.d = ujaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu7)) {
            return false;
        }
        gu7 gu7Var = (gu7) obj;
        return this.a == gu7Var.a && e77.i(this.b, gu7Var.b) && this.c == gu7Var.c && this.d == gu7Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return this.d.hashCode() + bjb.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "LimitStatus(category=" + this.a + ", currentCount=" + this.b + ", maxLimit=" + this.c + ", severity=" + this.d + ")";
    }
}
