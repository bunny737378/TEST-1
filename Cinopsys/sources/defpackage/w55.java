package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w55 implements uc2 {
    public static final v55 Companion = new v55();
    public final String a;

    public /* synthetic */ w55(int i, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w55) && e77.i(this.a, ((w55) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("FavouritesKey(userSlug=", this.a, ")");
    }

    public w55(String str) {
        this.a = str;
    }
}
