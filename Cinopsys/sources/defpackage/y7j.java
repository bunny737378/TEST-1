package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y7j {
    public final List a;
    public final List b;

    public y7j(int i, ArrayList arrayList) {
        int i2 = i & 1;
        mp4 mp4Var = mp4.q;
        this.a = i2 != 0 ? mp4Var : arrayList;
        this.b = mp4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7j)) {
            return false;
        }
        y7j y7jVar = (y7j) obj;
        return e77.i(this.a, y7jVar.a) && e77.i(this.b, y7jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WatchlistResult(items=" + this.a + ", extractedColors=" + this.b + ")";
    }

    public y7j(List list, List list2) {
        this.a = list;
        this.b = list2;
    }
}
