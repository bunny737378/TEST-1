package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class buh {
    public static final auh Companion = new auh();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ buh(int i, String str, String str2, String str3) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof buh)) {
            return false;
        }
        buh buhVar = (buh) obj;
        return e77.i(this.a, buhVar.a) && e77.i(this.b, buhVar.b) && e77.i(this.c, buhVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.t("TraktCommentActivities(likedAt=", this.a, ", reactedAt=", this.b, ", blockedAt="), this.c, ")");
    }
}
