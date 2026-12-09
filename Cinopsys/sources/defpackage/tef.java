package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tef {
    public static final sef Companion = new sef();
    public final String a;
    public final String b;
    public final krf c;
    public final String d;

    public /* synthetic */ tef(int i, String str, String str2, krf krfVar, String str3) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, ref.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = krfVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tef)) {
            return false;
        }
        tef tefVar = (tef) obj;
        return e77.i(this.a, tefVar.a) && e77.i(this.b, tefVar.b) && e77.i(this.c, tefVar.c) && e77.i(this.d, tefVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SimklListWriteMovie(to=", this.a, ", title=", this.b, ", ids=");
        sbT.append(this.c);
        sbT.append(", watchedAt=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }

    public tef(String str, String str2, krf krfVar, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = krfVar;
        this.d = str3;
    }
}
