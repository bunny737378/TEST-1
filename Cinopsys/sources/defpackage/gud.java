package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gud implements uc2 {
    public static final fud Companion = new fud();
    public final String a;
    public final int b;
    public final String c;

    public /* synthetic */ gud(int i, int i2, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, eud.a.e());
            throw null;
        }
        this.a = str;
        this.b = i2;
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
        if (!(obj instanceof gud)) {
            return false;
        }
        gud gudVar = (gud) obj;
        return e77.i(this.a, gudVar.a) && this.b == gudVar.b && e77.i(this.c, gudVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(b3.n("SeasonCommentsKey(showBackendId=", this.b, this.a, ", seasonNumber=", ", title="), this.c, ")");
    }

    public gud(int i, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
    }
}
