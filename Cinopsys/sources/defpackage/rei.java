package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rei {
    public static final qei Companion = new qei();
    public final String a;
    public final String b;

    public /* synthetic */ rei(int i, String str, String str2) {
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
        if (!(obj instanceof rei)) {
            return false;
        }
        rei reiVar = (rei) obj;
        return e77.i(this.a, reiVar.a) && e77.i(this.b, reiVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("TraktUserIds(slug=", this.a, ", uuid=", this.b, ")");
    }

    public rei(String str) {
        this.a = str;
        this.b = null;
    }
}
