package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fsf {
    public final Object a;
    public final v5a b;
    public final List c;
    public final List d;
    public final cz2 e = new cz2(-322904035, true, new m0(this, 10));

    public fsf(Object obj, v5a v5aVar, List list) {
        this.a = obj;
        this.b = v5aVar;
        this.c = list;
        this.d = bn1.N(v5aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fsf.class != obj.getClass()) {
            return false;
        }
        fsf fsfVar = (fsf) obj;
        return e77.i(this.a, fsfVar.a) && e77.i(this.b, fsfVar.b) && this.c.equals(fsfVar.c) && e77.i(this.d, fsfVar.d);
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SinglePaneScene(key=" + this.a + ", entry=" + this.b + ", previousEntries=" + this.c + ", entries=" + this.d + ")";
    }
}
