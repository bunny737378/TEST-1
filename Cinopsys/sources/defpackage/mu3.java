package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mu3 {
    public final String a;
    public final long b;

    public mu3(String str, long j) {
        str.getClass();
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu3)) {
            return false;
        }
        mu3 mu3Var = (mu3) obj;
        return e77.i(this.a, mu3Var.a) && this.b == mu3Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DayMinutes(day=" + this.a + ", minutes=" + this.b + ")";
    }
}
