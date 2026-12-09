package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class id9 {
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final boolean f;

    public id9(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, boolean z) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = num4;
        this.e = num5;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id9)) {
            return false;
        }
        id9 id9Var = (id9) obj;
        return e77.i(this.a, id9Var.a) && e77.i(this.b, id9Var.b) && e77.i(this.c, id9Var.c) && e77.i(this.d, id9Var.d) && e77.i(this.e, id9Var.e) && this.f == id9Var.f;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.d;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("MediaCommunityStats(watchers=", this.a, ", plays=", this.b, ", collectors=");
        fk2.y(sbM, this.c, ", comments=", this.d, ", lists=");
        sbM.append(this.e);
        sbM.append(", listsIncludePrivate=");
        sbM.append(this.f);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ id9(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this(num, num2, num3, num4, num5, false);
    }
}
