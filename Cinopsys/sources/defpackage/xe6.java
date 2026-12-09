package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xe6 {
    public final List a;
    public final boolean b;

    public xe6(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe6)) {
            return false;
        }
        xe6 xe6Var = (xe6) obj;
        return e77.i(this.a, xe6Var.a) && this.b == xe6Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HistoryResult(items=" + this.a + ", hasMore=" + this.b + ")";
    }

    public /* synthetic */ xe6() {
        this(mp4.q, false);
    }
}
