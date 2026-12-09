package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ff6 {
    public final int a;
    public final String b;
    public final String c;

    public ff6(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ff6)) {
            return false;
        }
        ff6 ff6Var = (ff6) obj;
        return this.a == ff6Var.a && e77.i(this.b, ff6Var.b) && e77.i(this.c, ff6Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.s("HistoryWalkCursor(nextPage=", this.a, ", startAt=", this.b, ", endAt="), this.c, ")");
    }
}
