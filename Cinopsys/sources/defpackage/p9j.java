package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p9j {
    public static final o9j Companion = new o9j();
    public final String a;
    public final String b;

    public /* synthetic */ p9j(int i, String str, String str2) {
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

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9j)) {
            return false;
        }
        p9j p9jVar = (p9j) obj;
        return e77.i(this.a, p9jVar.a) && e77.i(this.b, p9jVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("WetrakrAccountInfo(username=", this.a, ", displayName=", this.b, ")");
    }
}
