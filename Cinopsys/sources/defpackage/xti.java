package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xti implements uc2 {
    public static final wti Companion = new wti();
    public final String a;
    public final String b;

    public /* synthetic */ xti(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, vti.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xti)) {
            return false;
        }
        xti xtiVar = (xti) obj;
        return e77.i(this.a, xtiVar.a) && e77.i(this.b, xtiVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("UserCommentsKey(userSlug=", this.a, ", displayName=", this.b, ")");
    }

    public xti(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
