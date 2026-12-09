package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d4i {
    public static final c4i Companion = new c4i();
    public static final zj7[] c = {e77.H(ip7.t, new u3i(4)), null};
    public final List a;
    public final j4i b;

    public /* synthetic */ d4i(int i, List list, j4i j4iVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = j4iVar;
        }
    }

    public final List a() {
        return this.a;
    }

    public final j4i b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4i)) {
            return false;
        }
        d4i d4iVar = (d4i) obj;
        return e77.i(this.a, d4iVar.a) && e77.i(this.b, d4iVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        j4i j4iVar = this.b;
        return iHashCode + (j4iVar != null ? j4iVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktPersonShowCredits(cast=" + this.a + ", crew=" + this.b + ")";
    }

    public d4i() {
        this.a = null;
        this.b = null;
    }
}
