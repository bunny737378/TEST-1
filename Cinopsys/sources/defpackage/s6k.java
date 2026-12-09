package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s6k {
    public final String a;
    public final Long b;
    public final Long c;
    public final Integer d;
    public final Integer e;
    public final String f;

    public s6k(String str, Long l, Long l2, Integer num, Integer num2, String str2) {
        str.getClass();
        this.a = str;
        this.b = l;
        this.c = l2;
        this.d = num;
        this.e = num2;
        this.f = str2;
    }

    public final String a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6k)) {
            return false;
        }
        s6k s6kVar = (s6k) obj;
        return e77.i(this.a, s6kVar.a) && e77.i(this.b, s6kVar.b) && e77.i(this.c, s6kVar.c) && e77.i(this.d, s6kVar.d) && e77.i(this.e, s6kVar.e) && e77.i(this.f, s6kVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrWriteIssue(bucket=" + this.a + ", id=" + this.b + ", showId=" + this.c + ", season=" + this.d + ", number=" + this.e + ", error=" + this.f + ")";
    }
}
