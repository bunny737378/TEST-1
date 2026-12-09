package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class are {
    public final List a;
    public final boolean b;

    public are(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof are)) {
            return false;
        }
        are areVar = (are) obj;
        return e77.i(this.a, areVar.a) && this.b == areVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShelfPage(items=" + this.a + ", hasMore=" + this.b + ")";
    }

    public /* synthetic */ are() {
        this(mp4.q, false);
    }
}
