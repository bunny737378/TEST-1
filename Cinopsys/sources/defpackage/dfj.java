package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dfj {
    public static final cfj Companion = new cfj();
    public final Double a;
    public final Integer b;

    public /* synthetic */ dfj(int i, Double d, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final Double a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dfj)) {
            return false;
        }
        dfj dfjVar = (dfj) obj;
        return e77.i(this.a, dfjVar.a) && e77.i(this.b, dfjVar.b);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrCommunityRating(rating=" + this.a + ", votes=" + this.b + ")";
    }
}
