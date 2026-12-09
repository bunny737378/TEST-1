package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vnj {
    public final Integer a;
    public final Integer b;
    public final Integer c;

    public vnj(Integer num, Integer num2, Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = num3;
    }

    public final Integer a() {
        return this.b;
    }

    public final Integer b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vnj)) {
            return false;
        }
        vnj vnjVar = (vnj) obj;
        return e77.i(this.a, vnjVar.a) && e77.i(this.b, vnjVar.b) && e77.i(this.c, vnjVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(bvc.m("WetrakrListLimits(lists=", this.a, ", itemsPerList=", this.b, ", totalItems="), this.c, ")");
    }
}
