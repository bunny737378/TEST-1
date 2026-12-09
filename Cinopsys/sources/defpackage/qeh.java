package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qeh {
    public static final peh Companion = new peh();
    public final String a;
    public final Integer b;

    public /* synthetic */ qeh(int i, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final Integer a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qeh)) {
            return false;
        }
        qeh qehVar = (qeh) obj;
        return e77.i(this.a, qehVar.a) && e77.i(this.b, qehVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbAggregateJob(job=" + this.a + ", episodeCount=" + this.b + ")";
    }
}
