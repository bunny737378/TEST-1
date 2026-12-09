package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pjj {
    public static final ojj Companion = new ojj();
    public static final zj7[] c = {e77.H(ip7.t, new avi(22)), null};
    public final List a;
    public final Integer b;

    public /* synthetic */ pjj(int i, Integer num, List list) {
        this.a = (i & 1) == 0 ? mp4.q : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pjj)) {
            return false;
        }
        pjj pjjVar = (pjj) obj;
        return e77.i(this.a, pjjVar.a) && e77.i(this.b, pjjVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "WetrakrFeedPage(items=" + this.a + ", total=" + this.b + ")";
    }
}
