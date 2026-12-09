package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e9i {
    public static final d9i Companion = new d9i();
    public static final zj7[] c = {null, e77.H(ip7.t, new u3i(21))};
    public final String a;
    public final List b;

    public /* synthetic */ e9i(int i, String str, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, c9i.a.e());
            throw null;
        }
        this.a = str;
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
        if (!(obj instanceof e9i)) {
            return false;
        }
        e9i e9iVar = (e9i) obj;
        return e77.i(this.a, e9iVar.a) && e77.i(this.b, e9iVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "TraktSentiment(sentiment=" + this.a + ", commentIds=" + this.b + ")";
    }
}
