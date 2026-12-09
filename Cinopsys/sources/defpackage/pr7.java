package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pr7 {
    public final rr7 a;
    public final int b;

    public pr7(rr7 rr7Var, int i) {
        rr7Var.getClass();
        this.a = rr7Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr7)) {
            return false;
        }
        pr7 pr7Var = (pr7) obj;
        return this.a == pr7Var.a && this.b == pr7Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LibrarySlice(status=" + this.a + ", count=" + this.b + ")";
    }
}
