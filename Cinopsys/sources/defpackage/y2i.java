package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y2i {
    public static final x2i Companion = new x2i();
    public final String a;

    public /* synthetic */ y2i(int i, String str) {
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
        return (obj instanceof y2i) && e77.i(this.a, ((y2i) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("TraktNotesActivities(updatedAt=", this.a, ")");
    }
}
