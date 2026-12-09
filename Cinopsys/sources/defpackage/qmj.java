package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qmj {
    public static final pmj Companion = new pmj();
    public final Integer a;
    public final Integer b;

    public /* synthetic */ qmj(int i, Integer num, Integer num2) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qmj)) {
            return false;
        }
        qmj qmjVar = (qmj) obj;
        return e77.i(this.a, qmjVar.a) && e77.i(this.b, qmjVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrListCounter(likes=" + this.a + ", comments=" + this.b + ")";
    }
}
