package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qaj {
    public static final paj Companion = new paj();
    public final Double a;
    public final Double b;
    public final Double c;
    public final Integer d;

    public /* synthetic */ qaj(int i, Double d, Double d2, Double d3, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qaj)) {
            return false;
        }
        qaj qajVar = (qaj) obj;
        return e77.i(this.a, qajVar.a) && e77.i(this.b, qajVar.b) && e77.i(this.c, qajVar.c) && e77.i(this.d, qajVar.d);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.d;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrAudienceRating(rating=" + this.a + ", normalizedRating=" + this.b + ", base=" + this.c + ", votes=" + this.d + ")";
    }
}
