package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uui {
    public final h3j a;
    public final int b;
    public final int c;
    public final int d;
    public final stc e;
    public final boolean f;
    public final boolean g;
    public final Integer h;

    public uui(h3j h3jVar, int i, int i2, int i3, stc stcVar, boolean z, boolean z2, Integer num, int i4) {
        i3 = (i4 & 8) != 0 ? 0 : i3;
        stcVar = (i4 & 16) != 0 ? new stc() : stcVar;
        z = (i4 & 32) != 0 ? true : z;
        z2 = (i4 & 64) != 0 ? true : z2;
        h3jVar.getClass();
        stcVar.getClass();
        this.a = h3jVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = stcVar;
        this.f = z;
        this.g = z2;
        this.h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uui)) {
            return false;
        }
        uui uuiVar = (uui) obj;
        return this.a.equals(uuiVar.a) && this.b == uuiVar.b && this.c == uuiVar.c && this.d == uuiVar.d && this.e.equals(uuiVar.e) && this.f == uuiVar.f && this.g == uuiVar.g && e77.i(this.h, uuiVar.h);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d((this.e.hashCode() + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31)) * 31, 31, this.f), 31, this.g);
        Integer num = this.h;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserStatsWithNetwork(watchStats=");
        sb.append(this.a);
        sb.append(", followersCount=");
        sb.append(this.b);
        sb.append(", followingCount=");
        lra.B(sb, this.c, ", friendsCount=", this.d, ", ratingDistribution=");
        sb.append(this.e);
        sb.append(", followersKnown=");
        sb.append(this.f);
        sb.append(", followingKnown=");
        sb.append(this.g);
        sb.append(", ratingsCount=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
