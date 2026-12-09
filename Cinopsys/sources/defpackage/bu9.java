package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bu9 implements uc2 {
    public static final au9 Companion = new au9();
    public final String a;
    public final String b;

    public /* synthetic */ bu9(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, zt9.a.e());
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
        if (!(obj instanceof bu9)) {
            return false;
        }
        bu9 bu9Var = (bu9) obj;
        return e77.i(this.a, bu9Var.a) && e77.i(this.b, bu9Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("MovieCommentsKey(backendId=", this.a, ", title=", this.b, ")");
    }

    public bu9(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
