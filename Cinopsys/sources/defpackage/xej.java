package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xej {
    public static final wej Companion = new wej();
    public final Long a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ xej(int i, Long l, String str, String str2, String str3) {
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
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xej)) {
            return false;
        }
        xej xejVar = (xej) obj;
        return e77.i(this.a, xejVar.a) && e77.i(this.b, xejVar.b) && e77.i(this.c, xejVar.c) && e77.i(this.d, xejVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(bvc.n("WetrakrCommentTranslation(id=", this.a, ", lang=", this.b, ", text="), this.c, ", source=", this.d, ")");
    }
}
