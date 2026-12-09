package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class teh {
    public static final seh Companion = new seh();
    public final String a;
    public final Integer b;

    public /* synthetic */ teh(int i, String str, Integer num) {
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

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof teh)) {
            return false;
        }
        teh tehVar = (teh) obj;
        return e77.i(this.a, tehVar.a) && e77.i(this.b, tehVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbAggregateRole(character=" + this.a + ", episodeCount=" + this.b + ")";
    }
}
