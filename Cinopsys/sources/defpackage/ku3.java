package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ku3 {
    public final String a;
    public final String b;
    public final Integer c;
    public final Integer d;

    public ku3(Integer num, Integer num2, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku3)) {
            return false;
        }
        ku3 ku3Var = (ku3) obj;
        return e77.i(this.a, ku3Var.a) && e77.i(this.b, ku3Var.b) && e77.i(this.c, ku3Var.c) && e77.i(this.d, ku3Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.o(tb2.t("DayItem(day=", this.a, ", name=", this.b, ", season="), this.c, ", episode=", this.d, ")");
    }
}
