package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fic {
    public static final eic Companion = new eic();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ fic(String str, int i, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, dic.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fic)) {
            return false;
        }
        fic ficVar = (fic) obj;
        return e77.i(this.a, ficVar.a) && e77.i(this.b, ficVar.b) && e77.i(this.c, ficVar.c) && e77.i(this.d, ficVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomUrl(urlLid=");
        sb.append((Object) de8.a(this.a));
        sb.append(", packageParam=");
        sb.append(this.b);
        sb.append(", appUserIdParam=");
        sb.append(this.c);
        sb.append(", envParam=");
        return tb2.p(sb, this.d, ')');
    }
}
