package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class epe {
    public final List a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ epe(int i, List list) {
        this((i & 1) != 0 ? null : list, false, false);
    }

    public static epe a(epe epeVar, boolean z, boolean z2, int i) {
        List list = epeVar.a;
        if ((i & 4) != 0) {
            z2 = epeVar.c;
        }
        epeVar.getClass();
        return new epe(list, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof epe)) {
            return false;
        }
        epe epeVar = (epe) obj;
        return e77.i(this.a, epeVar.a) && this.b == epeVar.b && this.c == epeVar.c;
    }

    public final int hashCode() {
        List list = this.a;
        return Boolean.hashCode(this.c) + tb2.d((list == null ? 0 : list.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SharedListsState(lists=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", failed=");
        return lra.r(sb, this.c, ")");
    }

    public epe(List list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }
}
