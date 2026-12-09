package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kfi {
    public static final jfi Companion = new jfi();
    public final String a;

    public /* synthetic */ kfi(int i, String str) {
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
        return (obj instanceof kfi) && e77.i(this.a, ((kfi) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("TraktWatchlistActivities(updatedAt=", this.a, ")");
    }
}
