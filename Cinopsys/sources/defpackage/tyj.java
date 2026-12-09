package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tyj {
    public static final syj Companion = new syj();
    public static final zj7[] b = {e77.H(ip7.t, new avi(28))};
    public final List a;

    public /* synthetic */ tyj(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, ryj.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tyj) && e77.i(this.a, ((tyj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("WetrakrReorderBody(items=", ")", this.a);
    }

    public tyj(List list) {
        list.getClass();
        this.a = list;
    }
}
