package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vth {
    public static final uth Companion = new uth();
    public static final zj7[] b = {e77.H(ip7.t, new w9e(29))};
    public final List a;

    public /* synthetic */ vth(int i, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vth) && e77.i(this.a, ((vth) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return bvc.i("TraktColors(poster=", ")", this.a);
    }

    public vth(List list) {
        this.a = list;
    }
}
