package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xy0 {
    public final int a;
    public final Integer b;
    public final Long c;
    public final boolean d;

    public xy0(int i, Integer num, Long l, boolean z) {
        this.a = i;
        this.b = num;
        this.c = l;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xy0)) {
            return false;
        }
        xy0 xy0Var = (xy0) obj;
        return this.a == xy0Var.a && e77.i(this.b, xy0Var.b) && e77.i(this.c, xy0Var.c) && this.d == xy0Var.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BackendQuotaView(limit=" + this.a + ", used=" + this.b + ", resetEpochSeconds=" + this.c + ", isLive=" + this.d + ")";
    }
}
