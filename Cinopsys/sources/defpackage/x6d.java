package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x6d {
    public static final w6d Companion = new w6d();
    public static final zj7[] b = {e77.H(ip7.t, new noc(18))};
    public final List a;

    public /* synthetic */ x6d(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, v6d.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x6d) && e77.i(this.a, ((x6d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("ReorderListItemsRequest(rank=", ")", this.a);
    }

    public x6d(ArrayList arrayList) {
        this.a = arrayList;
    }
}
