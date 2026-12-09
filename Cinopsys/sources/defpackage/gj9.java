package defpackage;

import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gj9 {
    public final int a;
    public final ea8 b;
    public final List c;
    public final List d;
    public final LinkedHashSet e;
    public final LinkedHashSet f;
    public final int g;

    public gj9(int i, ea8 ea8Var, List list, List list2, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, int i2) {
        ea8Var.getClass();
        list.getClass();
        list2.getClass();
        this.a = i;
        this.b = ea8Var;
        this.c = list;
        this.d = list2;
        this.e = linkedHashSet;
        this.f = linkedHashSet2;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj9)) {
            return false;
        }
        gj9 gj9Var = (gj9) obj;
        return this.a == gj9Var.a && e77.i(this.b, gj9Var.b) && e77.i(this.c, gj9Var.c) && e77.i(this.d, gj9Var.d) && this.e.equals(gj9Var.e) && this.f.equals(gj9Var.f) && this.g == gj9Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + ((this.f.hashCode() + ((this.e.hashCode() + bjb.f(bjb.f((this.b.q.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoryBucket(yearsAgo=");
        sb.append(this.a);
        sb.append(", date=");
        sb.append(this.b);
        sb.append(", plays=");
        b3.y(sb, this.c, ", ratings=", this.d, ", favouriteMovieIds=");
        sb.append(this.e);
        sb.append(", favouriteShowIds=");
        sb.append(this.f);
        sb.append(", monthsAgo=");
        return bjb.r(sb, this.g, ")");
    }
}
