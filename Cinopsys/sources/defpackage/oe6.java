package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oe6 {
    public final long a;
    public final String b;
    public final String c;

    public oe6(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe6)) {
            return false;
        }
        oe6 oe6Var = (oe6) obj;
        return this.a == oe6Var.a && e77.i(this.b, oe6Var.b) && e77.i(this.c, oe6Var.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.t(ee6.j(this.a, "HistoryEntityTitleRow(id=", ", mediaTitle=", this.b), ", showTitle=", this.c, ")");
    }
}
