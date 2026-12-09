package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rbf {
    public static final qbf Companion = new qbf();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ rbf(int i, Long l, String str, String str2, String str3, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rbf)) {
            return false;
        }
        rbf rbfVar = (rbf) obj;
        return e77.i(this.a, rbfVar.a) && e77.i(this.b, rbfVar.b) && e77.i(this.c, rbfVar.c) && e77.i(this.d, rbfVar.d) && e77.i(this.e, rbfVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("SimklListItemIds(simklId=", this.a, ", slug=", this.b, ", imdb=");
        tb2.A(sbN, this.c, ", tmdb=", this.d, ", tvdb=");
        return tb2.q(sbN, this.e, ")");
    }
}
