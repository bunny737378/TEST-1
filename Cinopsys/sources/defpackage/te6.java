package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class te6 {
    public final int a;
    public final boolean b;
    public final Set c;
    public final Set d;

    public te6(int i, boolean z, Set set, Set set2) {
        set.getClass();
        set2.getClass();
        this.a = i;
        this.b = z;
        this.c = set;
        this.d = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te6)) {
            return false;
        }
        te6 te6Var = (te6) obj;
        return this.a == te6Var.a && this.b == te6Var.b && e77.i(this.c, te6Var.c) && e77.i(this.d, te6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + tb2.d(Integer.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "HistoryPullOutcome(newRows=" + this.a + ", complete=" + this.b + ", arrivedMovieIds=" + this.c + ", arrivedShowIds=" + this.d + ")";
    }
}
