package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class uhf {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;

    public uhf(Set set, Set set2, Set set3, Set set4, Set set5) {
        set.getClass();
        set2.getClass();
        set3.getClass();
        set4.getClass();
        set5.getClass();
        this.a = set;
        this.b = set2;
        this.c = set3;
        this.d = set4;
        this.e = set5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uhf)) {
            return false;
        }
        uhf uhfVar = (uhf) obj;
        return e77.i(this.a, uhfVar.a) && e77.i(this.b, uhfVar.b) && e77.i(this.c, uhfVar.c) && e77.i(this.d, uhfVar.d) && e77.i(this.e, uhfVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BucketIds(showPlantowatch=" + this.a + ", showHold=" + this.b + ", showDropped=" + this.c + ", moviePlantowatch=" + this.d + ", movieDropped=" + this.e + ")";
    }
}
