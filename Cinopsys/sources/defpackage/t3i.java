package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class t3i {
    public static final s3i Companion = new s3i();
    public static final zj7[] c = {e77.H(ip7.t, new psh(21)), null};
    public final List a;
    public final l1i b;

    public /* synthetic */ t3i(int i, List list, l1i l1iVar) {
        if (2 != (i & 2)) {
            n7b.c0(i, 2, r3i.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        this.b = l1iVar;
    }

    public final List a() {
        return this.a;
    }

    public final l1i b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3i)) {
            return false;
        }
        t3i t3iVar = (t3i) obj;
        return e77.i(this.a, t3iVar.a) && e77.i(this.b, t3iVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        return this.b.hashCode() + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public final String toString() {
        return "TraktPersonMovieCrewCredit(jobs=" + this.a + ", movie=" + this.b + ")";
    }
}
