package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sq8 {
    public static final rq8 Companion = new rq8();
    public static final zj7[] e = {null, null, null, e77.H(ip7.t, new cl8(6))};
    public final Boolean a;
    public final Integer b;
    public final String c;
    public final List d;

    public /* synthetic */ sq8(int i, Boolean bool, Integer num, String str, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = mp4.q;
        } else {
            this.d = list;
        }
    }

    public final Integer a() {
        return this.b;
    }

    public final Boolean b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final List d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq8)) {
            return false;
        }
        sq8 sq8Var = (sq8) obj;
        return e77.i(this.a, sq8Var.a) && e77.i(this.b, sq8Var.b) && e77.i(this.c, sq8Var.c) && e77.i(this.d, sq8Var.d);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MdblistDiscussionLikeResponse(liked=" + this.a + ", likeCount=" + this.b + ", myReaction=" + this.c + ", reactions=" + this.d + ")";
    }
}
