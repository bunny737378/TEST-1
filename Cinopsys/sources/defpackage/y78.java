package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y78 {
    public final z78 a;
    public final i1g b;
    public final String c;

    public y78(z78 z78Var, i1g i1gVar, String str) {
        this.a = z78Var;
        this.b = i1gVar;
        this.c = str;
    }

    public static y78 a(y78 y78Var, z78 z78Var, i1g i1gVar, int i) {
        if ((i & 1) != 0) {
            z78Var = y78Var.a;
        }
        if ((i & 2) != 0) {
            i1gVar = y78Var.b;
        }
        String str = (i & 4) != 0 ? y78Var.c : "";
        y78Var.getClass();
        z78Var.getClass();
        i1gVar.getClass();
        return new y78(z78Var, i1gVar, str);
    }

    public final i1g b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y78)) {
            return false;
        }
        y78 y78Var = (y78) obj;
        return this.a == y78Var.a && this.b == y78Var.b && this.c.equals(y78Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListsFilterState(sortOption=");
        sb.append(this.a);
        sb.append(", sortDirection=");
        sb.append(this.b);
        sb.append(", searchQuery=");
        return tb2.q(sb, this.c, ")");
    }
}
