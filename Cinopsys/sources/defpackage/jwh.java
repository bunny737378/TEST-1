package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jwh {
    public static final iwh Companion = new iwh();
    public static final zj7[] c = {e77.H(ip7.t, new psh(3)), null};
    public final List a;
    public final mwh b;

    public /* synthetic */ jwh(int i, List list, mwh mwhVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = mwhVar;
        }
    }

    public final List a() {
        return this.a;
    }

    public final mwh b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jwh)) {
            return false;
        }
        jwh jwhVar = (jwh) obj;
        return e77.i(this.a, jwhVar.a) && e77.i(this.b, jwhVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        mwh mwhVar = this.b;
        return iHashCode + (mwhVar != null ? mwhVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktCredits(cast=" + this.a + ", crew=" + this.b + ")";
    }

    public jwh() {
        this.a = null;
        this.b = null;
    }
}
