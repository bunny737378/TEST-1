package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a0i {
    public static final zzh Companion = new zzh();
    public static final zj7[] b = {e77.H(ip7.t, new wwh(8))};
    public final List a;

    public /* synthetic */ a0i(int i, List list) {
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
        return (obj instanceof a0i) && e77.i(this.a, ((a0i) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return bvc.i("TraktListImages(posters=", ")", this.a);
    }
}
