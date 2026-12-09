package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q45 {
    public static final p45 Companion = new p45();
    public final String a;
    public final Integer b;

    public /* synthetic */ q45(int i, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q45)) {
            return false;
        }
        q45 q45Var = (q45) obj;
        return e77.i(this.a, q45Var.a) && e77.i(this.b, q45Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "FavouriteListMeta(updatedAt=" + this.a + ", itemCount=" + this.b + ")";
    }
}
