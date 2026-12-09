package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sa2 {
    public final e9g a;
    public final String b;
    public final String c;

    public sa2(e9g e9gVar, String str, String str2) {
        this.a = e9gVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa2)) {
            return false;
        }
        sa2 sa2Var = (sa2) obj;
        return this.a.equals(sa2Var.a) && e77.i(this.b, sa2Var.b) && e77.i(this.c, sa2Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChippedPoster(poster=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        sb.append(", detail=");
        return tb2.q(sb, this.c, ")");
    }
}
