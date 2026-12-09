package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fqc {
    public final String a;
    public final Integer b;
    public final Integer c;

    public fqc(Integer num, Integer num2, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fqc)) {
            return false;
        }
        fqc fqcVar = (fqc) obj;
        return e77.i(this.a, fqcVar.a) && e77.i(this.b, fqcVar.b) && e77.i(this.c, fqcVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(b3.o("RangePresetOption(label=", this.a, ", from=", this.b, ", to="), this.c, ")");
    }
}
