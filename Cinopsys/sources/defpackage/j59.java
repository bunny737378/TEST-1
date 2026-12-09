package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class j59 {
    public final Map a;
    public final Set b;
    public final int c;

    public j59(Map map, Set set, int i) {
        this.a = map;
        this.b = set;
        this.c = i;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b.size() + this.a.size();
    }

    public final Map c() {
        return this.a;
    }

    public final Set d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j59)) {
            return false;
        }
        j59 j59Var = (j59) obj;
        return this.a.equals(j59Var.a) && this.b.equals(j59Var.b) && this.c == j59Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchResolution(resolved=");
        sb.append(this.a);
        sb.append(", unresolved=");
        sb.append(this.b);
        sb.append(", failedChunks=");
        return bjb.r(sb, this.c, ")");
    }
}
