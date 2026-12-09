package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xre {
    public final String a;
    public final boolean b;
    public final boolean c;

    public xre(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xre)) {
            return false;
        }
        xre xreVar = (xre) obj;
        return e77.i(this.a, xreVar.a) && this.b == xreVar.b && this.c == xreVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowBasicTrackingInfo(backendId=");
        sb.append(this.a);
        sb.append(", isInWatchlist=");
        sb.append(this.b);
        sb.append(", hasRating=");
        return lra.r(sb, this.c, ")");
    }
}
