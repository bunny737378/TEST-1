package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vnh {
    public static final unh Companion = new unh();
    public static final zj7[] c = {null, e77.H(ip7.t, new sjh(28))};
    public final Integer a;
    public final List b;

    public /* synthetic */ vnh(int i, Integer num, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vnh)) {
            return false;
        }
        vnh vnhVar = (vnh) obj;
        return e77.i(this.a, vnhVar.a) && e77.i(this.b, vnhVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "TmdbVideosResponse(id=" + this.a + ", results=" + this.b + ")";
    }
}
