package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nr8 {
    public static final mr8 Companion = new mr8();
    public final String a;
    public final v49 b;
    public final q49 c;

    public /* synthetic */ nr8(int i, q49 q49Var, v49 v49Var, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = v49Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = q49Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr8)) {
            return false;
        }
        nr8 nr8Var = (nr8) obj;
        return e77.i(this.a, nr8Var.a) && e77.i(this.b, nr8Var.b) && e77.i(this.c, nr8Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        v49 v49Var = this.b;
        int iHashCode2 = (iHashCode + (v49Var == null ? 0 : v49Var.hashCode())) * 31;
        q49 q49Var = this.c;
        return iHashCode2 + (q49Var != null ? q49Var.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistDroppedSeason(droppedAt=" + this.a + ", show=" + this.b + ", season=" + this.c + ")";
    }
}
