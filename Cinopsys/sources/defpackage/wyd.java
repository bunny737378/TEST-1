package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wyd {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;

    public wyd(Map map, Map map2, Map map3, Map map4) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wyd)) {
            return false;
        }
        wyd wydVar = (wyd) obj;
        return e77.i(this.a, wydVar.a) && e77.i(this.b, wydVar.b) && e77.i(this.c, wydVar.c) && e77.i(this.d, wydVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bvc.f(bvc.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "EpisodeStateSnapshot(ratings=" + this.a + ", watchedStatuses=" + this.b + ", watchedTimestamps=" + this.c + ", plays=" + this.d + ")";
    }
}
