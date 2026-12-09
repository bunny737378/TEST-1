package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qzh {
    public static final pzh Companion = new pzh();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ qzh(String str, int i, String str2, String str3, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qzh)) {
            return false;
        }
        qzh qzhVar = (qzh) obj;
        return e77.i(this.a, qzhVar.a) && e77.i(this.b, qzhVar.b) && e77.i(this.c, qzhVar.c) && e77.i(this.d, qzhVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.t("TraktListActivities(likedAt=", this.a, ", reactedAt=", this.b, ", updatedAt="), this.c, ", commentedAt=", this.d, ")");
    }
}
