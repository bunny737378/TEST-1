package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qt7 {
    public final wt7 a;
    public final i1g b;
    public final String c;

    public qt7(wt7 wt7Var, i1g i1gVar, String str) {
        this.a = wt7Var;
        this.b = i1gVar;
        this.c = str;
    }

    public static qt7 a(qt7 qt7Var, wt7 wt7Var, i1g i1gVar, String str, int i) {
        if ((i & 1) != 0) {
            wt7Var = qt7Var.a;
        }
        if ((i & 2) != 0) {
            i1gVar = qt7Var.b;
        }
        if ((i & 4) != 0) {
            str = qt7Var.c;
        }
        qt7Var.getClass();
        wt7Var.getClass();
        i1gVar.getClass();
        str.getClass();
        return new qt7(wt7Var, i1gVar, str);
    }

    public final i1g b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt7)) {
            return false;
        }
        qt7 qt7Var = (qt7) obj;
        return this.a == qt7Var.a && this.b == qt7Var.b && this.c.equals(qt7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LikedListsFilterState(sortOption=");
        sb.append(this.a);
        sb.append(", sortDirection=");
        sb.append(this.b);
        sb.append(", searchQuery=");
        return tb2.q(sb, this.c, ")");
    }
}
