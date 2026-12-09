package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class whf {
    public final int a;
    public final Set b;
    public final Set c;
    public final Set d;

    public whf(int i, Set set, Set set2, Set set3) {
        this.a = i;
        this.b = set;
        this.c = set2;
        this.d = set3;
    }

    public final int a() {
        return this.a;
    }

    public final Set b() {
        return this.d;
    }

    public final Set c() {
        return this.c;
    }

    public final Set d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof whf)) {
            return false;
        }
        whf whfVar = (whf) obj;
        return this.a == whfVar.a && e77.i(this.b, whfVar.b) && e77.i(this.c, whfVar.c) && e77.i(this.d, whfVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "IngestShowResult(count=" + this.a + ", plantowatchIds=" + this.b + ", holdIds=" + this.c + ", droppedIds=" + this.d + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ whf() {
        tp4 tp4Var = tp4.q;
        this(0, tp4Var, tp4Var, tp4Var);
    }
}
