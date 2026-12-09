package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class alb {
    public static final zkb Companion = new zkb();
    public final String a;
    public final String b;

    public /* synthetic */ alb(int i, String str, String str2) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof alb)) {
            return false;
        }
        alb albVar = (alb) obj;
        return e77.i(this.a, albVar.a) && e77.i(this.b, albVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("PlexIds(guid=", this.a, ", slug=", this.b, ")");
    }
}
