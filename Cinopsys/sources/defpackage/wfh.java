package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wfh {
    public static final vfh Companion = new vfh();
    public final int a;
    public final String b;
    public final String c;

    public /* synthetic */ wfh(int i, int i2, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ufh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wfh)) {
            return false;
        }
        wfh wfhVar = (wfh) obj;
        return this.a == wfhVar.a && e77.i(this.b, wfhVar.b) && e77.i(this.c, wfhVar.c);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(tb2.s("TmdbCreator(id=", this.a, ", name=", this.b, ", profilePath="), this.c, ")");
    }
}
