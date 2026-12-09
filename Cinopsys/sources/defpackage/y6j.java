package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y6j {
    public final boolean a;
    public final Float b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public y6j(boolean z, Float f, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = f;
        this.c = i;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6j)) {
            return false;
        }
        y6j y6jVar = (y6j) obj;
        return this.a == y6jVar.a && e77.i(this.b, y6jVar.b) && this.c == y6jVar.c && this.d == y6jVar.d && this.e == y6jVar.e && this.f == y6jVar.f;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Float f = this.b;
        return Boolean.hashCode(this.f) + tb2.d(tb2.d(bjb.b(this.c, (iHashCode + (f == null ? 0 : f.hashCode())) * 31, 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchingPill(isCaughtUp=");
        sb.append(this.a);
        sb.append(", fraction=");
        sb.append(this.b);
        sb.append(", percent=");
        bvc.y(sb, this.c, ", known=", this.d, ", canHold=");
        return lra.s(sb, this.e, ", isHeld=", this.f, ")");
    }
}
