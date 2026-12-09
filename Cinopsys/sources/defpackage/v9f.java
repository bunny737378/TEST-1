package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v9f {
    public static final u9f Companion = new u9f();
    public final Integer a;
    public final Integer b;

    public /* synthetic */ v9f(int i, Integer num, Integer num2) {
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
        if (!(obj instanceof v9f)) {
            return false;
        }
        v9f v9fVar = (v9f) obj;
        return e77.i(this.a, v9fVar.a) && e77.i(this.b, v9fVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklEpisodeTvdbNumber(season=" + this.a + ", episode=" + this.b + ")";
    }
}
