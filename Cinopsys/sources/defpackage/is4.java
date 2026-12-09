package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class is4 {
    public final int a;
    public final String b;
    public final String c;

    public is4(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is4)) {
            return false;
        }
        is4 is4Var = (is4) obj;
        return this.a == is4Var.a && e77.i(this.b, is4Var.b) && e77.i(this.c, is4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return tb2.q(tb2.s("EntityFilmDay(entityId=", this.a, ", name=", this.b, ", day="), this.c, ")");
    }
}
