package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c1a {
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    public c1a(String str, String str2, String str3, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1a)) {
            return false;
        }
        c1a c1aVar = (c1a) obj;
        return e77.i(this.a, c1aVar.a) && e77.i(this.b, c1aVar.b) && e77.i(this.c, c1aVar.c) && e77.i(this.d, c1aVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MovieTranslation(title=", this.a, ", overview=", this.b, ", tagline=");
        sbT.append(this.c);
        sbT.append(", genres=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
