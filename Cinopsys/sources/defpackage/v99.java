package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v99 {
    public static final u99 Companion = new u99();
    public final int a;
    public final String b;
    public final Double c;
    public final String d;

    public /* synthetic */ v99(int i, int i2, Double d, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, t99.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v99)) {
            return false;
        }
        v99 v99Var = (v99) obj;
        return this.a == v99Var.a && e77.i(this.b, v99Var.b) && e77.i(this.c, v99Var.c) && e77.i(this.d, v99Var.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("MdblistWriteEpisode(number=", this.a, ", watchedAt=", this.b, ", rating=");
        sbS.append(this.c);
        sbS.append(", ratedAt=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }

    public v99(int i, String str, Double d, String str2) {
        this.a = i;
        this.b = str;
        this.c = d;
        this.d = str2;
    }
}
