package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nfh {
    public static final mfh Companion = new mfh();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ nfh(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, lfh.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nfh)) {
            return false;
        }
        nfh nfhVar = (nfh) obj;
        return e77.i(this.a, nfhVar.a) && e77.i(this.b, nfhVar.b) && e77.i(this.c, nfhVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.t("TmdbCountry(code=", this.a, ", englishName=", this.b, ", nativeName="), this.c, ")");
    }

    public nfh(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
