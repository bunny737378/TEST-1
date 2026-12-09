package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n3i {
    public static final m3i Companion = new m3i();
    public static final zj7[] c = {e77.H(ip7.t, new psh(19)), null};
    public final List a;
    public final l1i b;

    public /* synthetic */ n3i(int i, List list, l1i l1iVar) {
        if (2 != (i & 2)) {
            n7b.c0(i, 2, l3i.a.e());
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
        if (!(obj instanceof n3i)) {
            return false;
        }
        n3i n3iVar = (n3i) obj;
        return e77.i(this.a, n3iVar.a) && e77.i(this.b, n3iVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        return this.b.hashCode() + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public final String toString() {
        return "TraktPersonMovieCastCredit(characters=" + this.a + ", movie=" + this.b + ")";
    }
}
