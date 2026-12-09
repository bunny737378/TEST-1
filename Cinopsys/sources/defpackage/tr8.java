package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tr8 {
    public static final sr8 Companion = new sr8();
    public final String a;
    public final v49 b;
    public final Boolean c;

    public /* synthetic */ tr8(int i, String str, v49 v49Var, Boolean bool) {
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
            this.c = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr8)) {
            return false;
        }
        tr8 tr8Var = (tr8) obj;
        return e77.i(this.a, tr8Var.a) && e77.i(this.b, tr8Var.b) && e77.i(this.c, tr8Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        v49 v49Var = this.b;
        int iHashCode2 = (iHashCode + (v49Var == null ? 0 : v49Var.hashCode())) * 31;
        Boolean bool = this.c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistDroppedShow(droppedAt=" + this.a + ", show=" + this.b + ", onHold=" + this.c + ")";
    }
}
