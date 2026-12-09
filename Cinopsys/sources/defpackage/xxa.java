package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xxa {
    public final h3j a;
    public final sza b;
    public final List c;
    public final ArrayList d;

    public xxa(h3j h3jVar, sza szaVar, List list, ArrayList arrayList) {
        h3jVar.getClass();
        szaVar.getClass();
        list.getClass();
        this.a = h3jVar;
        this.b = szaVar;
        this.c = list;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xxa)) {
            return false;
        }
        xxa xxaVar = (xxa) obj;
        return e77.i(this.a, xxaVar.a) && e77.i(this.b, xxaVar.b) && e77.i(this.c, xxaVar.c) && this.d.equals(xxaVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "ProfileContentUpdate(watchStats=" + this.a + ", watchedResult=" + this.b + ", watchlistMovieEntities=" + this.c + ", watchlistShowEntities=" + this.d + ")";
    }
}
