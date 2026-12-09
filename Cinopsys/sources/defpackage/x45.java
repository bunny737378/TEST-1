package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x45 {
    public static final w45 Companion = new w45();
    public static final zj7[] b = {e77.H(ip7.t, new ee4(14))};
    public final List a;

    public /* synthetic */ x45(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, v45.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x45) && e77.i(this.a, ((x45) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("FavouriteReorderRequest(rank=", ")", this.a);
    }

    public x45(ArrayList arrayList) {
        this.a = arrayList;
    }
}
