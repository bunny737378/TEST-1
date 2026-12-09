package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vre implements uc2 {
    public static final ure Companion = new ure();
    public final String a;
    public final String b;

    public /* synthetic */ vre(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, tre.a.e());
            throw null;
        }
        this.a = str;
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
        if (!(obj instanceof vre)) {
            return false;
        }
        vre vreVar = (vre) obj;
        return e77.i(this.a, vreVar.a) && e77.i(this.b, vreVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("ShowCommentsKey(showBackendId=", this.a, ", title=", this.b, ")");
    }

    public vre(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
