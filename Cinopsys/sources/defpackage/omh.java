package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class omh {
    public static final nmh Companion = new nmh();
    public static final zj7[] d = {null, e77.H(ip7.t, new sjh(15)), null};
    public final int a;
    public final List b;
    public final int c;

    public /* synthetic */ omh(int i, int i2, List list, int i3) {
        if ((i & 1) == 0) {
            this.a = 1;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = mp4.q;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = 1;
        } else {
            this.c = i3;
        }
    }

    public final int a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof omh)) {
            return false;
        }
        omh omhVar = (omh) obj;
        return this.a == omhVar.a && e77.i(this.b, omhVar.b) && this.c == omhVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.f(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbReviewsResponse(page=");
        sb.append(this.a);
        sb.append(", results=");
        sb.append(this.b);
        sb.append(", totalPages=");
        return bjb.r(sb, this.c, ")");
    }
}
