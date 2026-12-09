package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q3i {
    public static final p3i Companion = new p3i();
    public static final zj7[] c = {e77.H(ip7.t, new psh(20)), null};
    public final List a;
    public final x3i b;

    public /* synthetic */ q3i(int i, List list, x3i x3iVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = x3iVar;
        }
    }

    public final List a() {
        return this.a;
    }

    public final x3i b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q3i)) {
            return false;
        }
        q3i q3iVar = (q3i) obj;
        return e77.i(this.a, q3iVar.a) && e77.i(this.b, q3iVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        x3i x3iVar = this.b;
        return iHashCode + (x3iVar != null ? x3iVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktPersonMovieCredits(cast=" + this.a + ", crew=" + this.b + ")";
    }

    public q3i() {
        this.a = null;
        this.b = null;
    }
}
