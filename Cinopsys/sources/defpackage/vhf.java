package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vhf {
    public final int a;
    public final Set b;
    public final Set c;

    public vhf(int i, Set set, Set set2) {
        this.a = i;
        this.b = set;
        this.c = set2;
    }

    public final int a() {
        return this.a;
    }

    public final Set b() {
        return this.c;
    }

    public final Set c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vhf)) {
            return false;
        }
        vhf vhfVar = (vhf) obj;
        return this.a == vhfVar.a && e77.i(this.b, vhfVar.b) && e77.i(this.c, vhfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "IngestMovieResult(count=" + this.a + ", plantowatchIds=" + this.b + ", droppedIds=" + this.c + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ vhf() {
        tp4 tp4Var = tp4.q;
        this(0, tp4Var, tp4Var);
    }
}
