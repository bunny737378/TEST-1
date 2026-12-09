package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vla {
    public final ola a;
    public final Set b;
    public final Set c;

    public vla(ola olaVar, Set set, Set set2) {
        this.a = olaVar;
        this.b = set;
        this.c = set2;
    }

    public final ola a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vla)) {
            return false;
        }
        vla vlaVar = (vla) obj;
        return this.a.equals(vlaVar.a) && this.b.equals(vlaVar.b) && this.c.equals(vlaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "OfferingsResultData(offerings=" + this.a + ", requestedProductIds=" + this.b + ", notFoundProductIds=" + this.c + ')';
    }
}
