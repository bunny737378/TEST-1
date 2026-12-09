package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j1f {
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    public j1f(String str, String str2, String str3, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1f)) {
            return false;
        }
        j1f j1fVar = (j1f) obj;
        return e77.i(this.a, j1fVar.a) && e77.i(this.b, j1fVar.b) && e77.i(this.c, j1fVar.c) && e77.i(this.d, j1fVar.d);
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
        StringBuilder sbT = tb2.t("ShowTranslation(name=", this.a, ", overview=", this.b, ", tagline=");
        sbT.append(this.c);
        sbT.append(", genres=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
