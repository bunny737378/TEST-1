package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class suc {
    public final List a;
    public final nxc b;
    public final boolean c;

    public suc(List list, nxc nxcVar, boolean z) {
        this.a = list;
        this.b = nxcVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof suc)) {
            return false;
        }
        suc sucVar = (suc) obj;
        return this.a.equals(sucVar.a) && this.b.equals(sucVar.b) && this.c == sucVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingStripContent(chips=");
        sb.append(this.a);
        sb.append(", sheet=");
        sb.append(this.b);
        sb.append(", showSeeAll=");
        return lra.r(sb, this.c, ")");
    }
}
