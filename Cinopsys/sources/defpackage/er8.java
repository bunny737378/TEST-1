package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class er8 {
    public static final dr8 Companion = new dr8();
    public static final zj7[] c = {null, e77.H(ip7.t, new cl8(8))};
    public final boolean a;
    public final List b;

    public /* synthetic */ er8(int i, List list, boolean z) {
        this.a = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.b = mp4.q;
        } else {
            this.b = list;
        }
    }

    public final List a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er8)) {
            return false;
        }
        er8 er8Var = (er8) obj;
        return this.a == er8Var.a && e77.i(this.b, er8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MdblistDiscussionThread(hasMore=" + this.a + ", comments=" + this.b + ")";
    }
}
