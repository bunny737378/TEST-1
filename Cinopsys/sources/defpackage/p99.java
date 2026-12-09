package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p99 {
    public static final o99 Companion = new o99();
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;

    public /* synthetic */ p99(int i, Integer num, Integer num2, Integer num3, Integer num4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num4;
        }
    }

    public final int a() {
        Integer num = this.a;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = this.b;
        int iIntValue2 = iIntValue + (num2 != null ? num2.intValue() : 0);
        Integer num3 = this.c;
        int iIntValue3 = iIntValue2 + (num3 != null ? num3.intValue() : 0);
        Integer num4 = this.d;
        return iIntValue3 + (num4 != null ? num4.intValue() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p99)) {
            return false;
        }
        p99 p99Var = (p99) obj;
        return e77.i(this.a, p99Var.a) && e77.i(this.b, p99Var.b) && e77.i(this.c, p99Var.c) && e77.i(this.d, p99Var.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.d;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return fk2.o(bvc.m("MdblistWriteCounts(movies=", this.a, ", shows=", this.b, ", seasons="), this.c, ", episodes=", this.d, ")");
    }
}
