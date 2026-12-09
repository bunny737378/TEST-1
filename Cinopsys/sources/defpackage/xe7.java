package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xe7 {
    public static final we7 Companion = new we7();
    public static final zj7[] d = {e77.H(ip7.t, new rm5(23)), null, null};
    public final List a;
    public final int b;
    public final boolean c;

    public /* synthetic */ xe7(int i, int i2, List list, boolean z) {
        this.a = (i & 1) == 0 ? mp4.q : list;
        this.b = (i & 2) == 0 ? 1 : i2;
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe7)) {
            return false;
        }
        xe7 xe7Var = (xe7) obj;
        return e77.i(this.a, xe7Var.a) && this.b == xe7Var.b && this.c == xe7Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KlipyPage(data=");
        sb.append(this.a);
        sb.append(", currentPage=");
        sb.append(this.b);
        sb.append(", hasNext=");
        return lra.r(sb, this.c, ")");
    }
}
