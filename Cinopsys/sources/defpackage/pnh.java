package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pnh {
    public static final onh Companion = new onh();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ pnh(int i, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, nnh.a.e());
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pnh)) {
            return false;
        }
        pnh pnhVar = (pnh) obj;
        return e77.i(this.a, pnhVar.a) && e77.i(this.b, pnhVar.b) && e77.i(this.c, pnhVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(tb2.t("TmdbSpokenLanguage(iso6391=", this.a, ", englishName=", this.b, ", name="), this.c, ")");
    }
}
