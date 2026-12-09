package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vob {
    public static final uob Companion = new uob();
    public static final zj7[] c = {null, e77.H(ip7.t, new ngb(22))};
    public final vyh a;
    public final List b;

    public /* synthetic */ vob(int i, vyh vyhVar, List list) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, tob.a.e());
            throw null;
        }
        this.a = vyhVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vob)) {
            return false;
        }
        vob vobVar = (vob) obj;
        return e77.i(this.a, vobVar.a) && e77.i(this.b, vobVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "PostSeasonWithShow(ids=" + this.a + ", seasons=" + this.b + ")";
    }
}
