package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dq2 {
    public final List a;
    public final boolean b;

    public dq2(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq2)) {
            return false;
        }
        dq2 dq2Var = (dq2) obj;
        return this.a.equals(dq2Var.a) && this.b == dq2Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommentPage(comments=" + this.a + ", hasMore=" + this.b + ")";
    }
}
