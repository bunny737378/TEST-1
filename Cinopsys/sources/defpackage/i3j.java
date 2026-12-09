package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i3j {
    public final List a;
    public final List b;
    public final List c;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i3j(ArrayList arrayList, ArrayList arrayList2, int i) {
        int i2 = i & 1;
        mp4 mp4Var = mp4.q;
        this(i2 != 0 ? mp4Var : arrayList, (i & 2) != 0 ? mp4Var : arrayList2, mp4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3j)) {
            return false;
        }
        i3j i3jVar = (i3j) obj;
        return e77.i(this.a, i3jVar.a) && e77.i(this.b, i3jVar.b) && e77.i(this.c, i3jVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return ee6.i(")", ee6.k("WatchedContentResult(watchedShows=", ", watchedMovies=", ", extractedColors=", this.a, this.b), this.c);
    }

    public i3j(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }
}
