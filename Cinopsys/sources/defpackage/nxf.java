package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nxf {
    public final List a;
    public final int b;
    public final boolean c;
    public final int d;

    public nxf(int i, int i2, List list, boolean z) {
        this.a = list;
        this.b = i;
        this.c = z;
        this.d = i2;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nxf)) {
            return false;
        }
        nxf nxfVar = (nxf) obj;
        return this.a.equals(nxfVar.a) && this.b == nxfVar.b && this.c == nxfVar.c && this.d == nxfVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "SmartListPage(items=" + this.a + ", page=" + this.b + ", hasMore=" + this.c + ", totalItems=" + this.d + ")";
    }
}
