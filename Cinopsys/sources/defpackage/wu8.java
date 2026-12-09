package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wu8 {
    public static final vu8 Companion = new vu8();
    public final String a;
    public final String b;

    public /* synthetic */ wu8(int i, String str, String str2) {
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
        if (!(obj instanceof wu8)) {
            return false;
        }
        wu8 wu8Var = (wu8) obj;
        return e77.i(this.a, wu8Var.a) && e77.i(this.b, wu8Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("MdblistListError(error=", this.a, ", code=", this.b, ")");
    }
}
