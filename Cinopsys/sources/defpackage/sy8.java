package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sy8 {
    public static final ry8 Companion = new ry8();
    public static final zj7[] b = {e77.H(ip7.t, new cl8(21))};
    public final List a;

    public /* synthetic */ sy8(int i, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sy8) && e77.i(this.a, ((sy8) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return bvc.i("MdblistPlayRemoveResponse(notFound=", ")", this.a);
    }
}
