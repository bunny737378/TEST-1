package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iu9 {
    public final Integer a;
    public final int b;

    public iu9(int i, Integer num) {
        this.a = num;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu9)) {
            return false;
        }
        iu9 iu9Var = (iu9) obj;
        return e77.i(this.a, iu9Var.a) && this.b == iu9Var.b;
    }

    public final int hashCode() {
        Integer num = this.a;
        return Integer.hashCode(this.b) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "WatchedMoviePlays(runtime=" + this.a + ", plays=" + this.b + ")";
    }
}
