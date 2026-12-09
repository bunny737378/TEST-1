package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gvh {
    public static final fvh Companion = new fvh();
    public final Integer a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ gvh(int i, Integer num, Integer num2, Integer num3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvh)) {
            return false;
        }
        gvh gvhVar = (gvh) obj;
        return e77.i(this.a, gvhVar.a) && e77.i(this.b, gvhVar.b) && e77.i(this.c, gvhVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(bvc.m("TraktCommentUserStats(rating=", this.a, ", playCount=", this.b, ", completedCount="), this.c, ")");
    }
}
