package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mq8 {
    public static final lq8 Companion = new lq8();
    public static final zj7[] o = {null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new cl8(5)), null, null};
    public final long a;
    public final hr8 b;
    public final String c;
    public final boolean d;
    public final String e;
    public final String f;
    public final Double g;
    public final int h;
    public final int i;
    public final boolean j;
    public final String k;
    public final List l;
    public final boolean m;
    public final Long n;

    public /* synthetic */ mq8(int i, long j, hr8 hr8Var, String str, boolean z, String str2, String str3, Double d, int i2, int i3, boolean z2, String str4, List list, boolean z3, Long l) {
        this.a = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = hr8Var;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = d;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i2;
        }
        if ((i & 256) == 0) {
            this.i = 0;
        } else {
            this.i = i3;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str4;
        }
        if ((i & 2048) == 0) {
            this.l = mp4.q;
        } else {
            this.l = list;
        }
        if ((i & 4096) == 0) {
            this.m = false;
        } else {
            this.m = z3;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = l;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.e;
    }

    public final long c() {
        return this.a;
    }

    public final int d() {
        return this.h;
    }

    public final boolean e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq8)) {
            return false;
        }
        mq8 mq8Var = (mq8) obj;
        return this.a == mq8Var.a && e77.i(this.b, mq8Var.b) && e77.i(this.c, mq8Var.c) && this.d == mq8Var.d && e77.i(this.e, mq8Var.e) && e77.i(this.f, mq8Var.f) && e77.i(this.g, mq8Var.g) && this.h == mq8Var.h && this.i == mq8Var.i && this.j == mq8Var.j && e77.i(this.k, mq8Var.k) && e77.i(this.l, mq8Var.l) && this.m == mq8Var.m && e77.i(this.n, mq8Var.n);
    }

    public final String f() {
        return this.k;
    }

    public final List g() {
        return this.l;
    }

    public final int h() {
        return this.i;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        hr8 hr8Var = this.b;
        int iD = tb2.d(bjb.e((iHashCode + (hr8Var == null ? 0 : hr8Var.hashCode())) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode2 = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.g;
        int iD2 = tb2.d(bjb.b(this.i, bjb.b(this.h, (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31, 31), 31), 31, this.j);
        String str3 = this.k;
        int iD3 = tb2.d(bjb.f((iD2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.l), 31, this.m);
        Long l = this.n;
        return iD3 + (l != null ? l.hashCode() : 0);
    }

    public final boolean i() {
        return this.d;
    }

    public final String j() {
        return this.f;
    }

    public final hr8 k() {
        return this.b;
    }

    public final Double l() {
        return this.g;
    }

    public final boolean m() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistDiscussionComment(id=");
        sb.append(this.a);
        sb.append(", user=");
        sb.append(this.b);
        sb.append(", content=");
        sb.append(this.c);
        sb.append(", spoiler=");
        sb.append(this.d);
        tb2.A(sb, ", createdAt=", this.e, ", updatedAt=", this.f);
        sb.append(", userRating=");
        sb.append(this.g);
        sb.append(", likeCount=");
        sb.append(this.h);
        sb.append(", replyCount=");
        sb.append(this.i);
        sb.append(", liked=");
        sb.append(this.j);
        sb.append(", myReaction=");
        sb.append(this.k);
        sb.append(", reactions=");
        sb.append(this.l);
        sb.append(", isOwner=");
        sb.append(this.m);
        sb.append(", commentId=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
