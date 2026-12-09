package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oxh {
    public static final nxh Companion = new nxh();
    public final String a;

    public /* synthetic */ oxh(int i, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oxh) && e77.i(this.a, ((oxh) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("TraktFavoritesActivities(updatedAt=", this.a, ")");
    }
}
