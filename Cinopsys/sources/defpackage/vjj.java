package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vjj {
    public static final ujj Companion = new ujj();
    public final Boolean a;
    public final Boolean b;

    public /* synthetic */ vjj(int i, Boolean bool, Boolean bool2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vjj)) {
            return false;
        }
        vjj vjjVar = (vjj) obj;
        return e77.i(this.a, vjjVar.a) && e77.i(this.b, vjjVar.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrFollowAnswer(ok=" + this.a + ", following=" + this.b + ")";
    }
}
