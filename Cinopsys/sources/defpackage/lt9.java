package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lt9 {
    public final long a;
    public final long b;

    public lt9(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final lt9 a(lt9 lt9Var) {
        return new lt9(rma.i(this.a, lt9Var.a), Math.max(this.b, lt9Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lt9)) {
            return false;
        }
        lt9 lt9Var = (lt9) obj;
        return rma.c(this.a, lt9Var.a) && this.b == lt9Var.b;
    }

    public final int hashCode() {
        return ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31) + 1237;
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + rma.k(this.a) + ", timeMillis=" + this.b + ", shouldApplyImmediately=false)";
    }
}
