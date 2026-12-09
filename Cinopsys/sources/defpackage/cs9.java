package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cs9 {
    public final String a;
    public final int b;

    public cs9(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs9)) {
            return false;
        }
        cs9 cs9Var = (cs9) obj;
        return e77.i(this.a, cs9Var.a) && this.b == cs9Var.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return tb2.n("MonthDayFacts(posterUrl=", this.a, ", minutes=", this.b, ")");
    }
}
