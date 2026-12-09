package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gdj {
    public static final fdj Companion = new fdj();
    public final Integer a;
    public final Integer b;

    public /* synthetic */ gdj(int i, Integer num, Integer num2) {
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
        if (!(obj instanceof gdj)) {
            return false;
        }
        gdj gdjVar = (gdj) obj;
        return e77.i(this.a, gdjVar.a) && e77.i(this.b, gdjVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrCommentCounter(likes=" + this.a + ", replies=" + this.b + ")";
    }
}
