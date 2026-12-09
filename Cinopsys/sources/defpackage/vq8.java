package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vq8 {
    public static final uq8 Companion = new uq8();
    public static final zj7[] c = {null, e77.H(ip7.t, new cl8(7))};
    public final boolean a;
    public final List b;

    public /* synthetic */ vq8(int i, List list, boolean z) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq8)) {
            return false;
        }
        vq8 vq8Var = (vq8) obj;
        return this.a == vq8Var.a && e77.i(this.b, vq8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MdblistDiscussionReplies(hasMore=" + this.a + ", replies=" + this.b + ")";
    }
}
