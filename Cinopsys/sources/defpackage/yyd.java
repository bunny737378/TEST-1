package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yyd {
    public final Double a;
    public final boolean b;
    public final h0e c;
    public final String d;
    public final int e;

    public yyd(Double d, boolean z, h0e h0eVar, String str, int i) {
        h0eVar.getClass();
        this.a = d;
        this.b = z;
        this.c = h0eVar;
        this.d = str;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yyd)) {
            return false;
        }
        yyd yydVar = (yyd) obj;
        return e77.i(this.a, yydVar.a) && this.b == yydVar.b && e77.i(this.c, yydVar.c) && e77.i(this.d, yydVar.d) && this.e == yydVar.e;
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (this.c.hashCode() + tb2.d((d == null ? 0 : d.hashCode()) * 31, 31, this.b)) * 31;
        String str = this.d;
        return Integer.hashCode(this.e) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeasonStateSnapshot(rating=");
        sb.append(this.a);
        sb.append(", isInWatchlist=");
        sb.append(this.b);
        sb.append(", watchState=");
        sb.append(this.c);
        sb.append(", lastWatchedAt=");
        sb.append(this.d);
        sb.append(", plays=");
        return bjb.r(sb, this.e, ")");
    }
}
