package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hmd {
    public final ArrayList a;
    public final int b;
    public final boolean c;
    public final int d;

    public hmd(ArrayList arrayList, int i, boolean z, int i2) {
        this.a = arrayList;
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
        if (!(obj instanceof hmd)) {
            return false;
        }
        hmd hmdVar = (hmd) obj;
        return this.a.equals(hmdVar.a) && this.b == hmdVar.b && this.c == hmdVar.c && this.d == hmdVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "SavedFilterPage(items=" + this.a + ", page=" + this.b + ", hasMore=" + this.c + ", totalItems=" + this.d + ")";
    }
}
