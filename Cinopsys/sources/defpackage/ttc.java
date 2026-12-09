package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ttc {
    public final Integer a;
    public final Double b;

    public ttc(Integer num, Double d) {
        this.a = num;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ttc)) {
            return false;
        }
        ttc ttcVar = (ttc) obj;
        return e77.i(this.a, ttcVar.a) && e77.i(this.b, ttcVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d = this.b;
        return iHashCode + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "RatingPair(rating=" + this.a + ", precise=" + this.b + ")";
    }
}
