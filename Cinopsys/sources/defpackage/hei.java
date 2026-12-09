package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hei {
    public static final gei Companion = new gei();
    public final long a;
    public final int b;
    public final String c;
    public final l1i d;
    public final hai e;

    public /* synthetic */ hei(int i, long j, int i2, String str, l1i l1iVar, hai haiVar) {
        this.a = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l1iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = haiVar;
        }
    }

    public final l1i a() {
        return this.d;
    }

    public final hai b() {
        return this.e;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hei)) {
            return false;
        }
        hei heiVar = (hei) obj;
        return this.a == heiVar.a && this.b == heiVar.b && e77.i(this.c, heiVar.c) && e77.i(this.d, heiVar.d) && e77.i(this.e, heiVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
        l1i l1iVar = this.d;
        int iHashCode = (iE + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.e;
        return iHashCode + (haiVar != null ? haiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fk2.p(this.b, this.a, "TraktTrendingSearchItem(id=", ", count=");
        sbP.append(", type=");
        sbP.append(this.c);
        sbP.append(", movie=");
        sbP.append(this.d);
        sbP.append(", show=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
