package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tt7 implements uc2 {
    public static final st7 Companion = new st7();
    public final String a;
    public final String b;

    public /* synthetic */ tt7(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, rt7.a.e());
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
        if (!(obj instanceof tt7)) {
            return false;
        }
        tt7 tt7Var = (tt7) obj;
        return e77.i(this.a, tt7Var.a) && e77.i(this.b, tt7Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("LikedListsKey(userSlug=", this.a, ", displayName=", this.b, ")");
    }

    public tt7(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
