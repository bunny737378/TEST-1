package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gvc {
    public final String a;
    public final double b;
    public final Integer c;
    public final Double d;
    public final Integer e;
    public final Integer f;
    public final String g;

    public gvc(String str, double d, Integer num, Double d2, Integer num2, Integer num3, String str2) {
        str.getClass();
        this.a = str;
        this.b = d;
        this.c = num;
        this.d = d2;
        this.e = num2;
        this.f = num3;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvc)) {
            return false;
        }
        gvc gvcVar = (gvc) obj;
        return e77.i(this.a, gvcVar.a) && Double.compare(this.b, gvcVar.b) == 0 && e77.i(this.c, gvcVar.c) && e77.i(this.d, gvcVar.d) && e77.i(this.e, gvcVar.e) && e77.i(this.f, gvcVar.f) && e77.i(this.g, gvcVar.g);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.d;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.g;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingsChartPoint(label=");
        sb.append(this.a);
        sb.append(", community=");
        sb.append(this.b);
        sb.append(", votes=");
        sb.append(this.c);
        sb.append(", userRating=");
        sb.append(this.d);
        sb.append(", season=");
        sb.append(this.e);
        sb.append(", episode=");
        sb.append(this.f);
        return bjb.t(sb, ", title=", this.g, ")");
    }
}
