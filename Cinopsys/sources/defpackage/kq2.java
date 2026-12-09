package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kq2 {
    public final long a;
    public final String b;
    public final String c;

    public kq2(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq2)) {
            return false;
        }
        kq2 kq2Var = (kq2) obj;
        return this.a == kq2Var.a && e77.i(this.b, kq2Var.b) && e77.i(this.c, kq2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return bjb.t(ee6.j(this.a, "CommentReactionEntity(commentId=", ", reactionType=", this.b), ", reactedAt=", this.c, ")");
    }
}
