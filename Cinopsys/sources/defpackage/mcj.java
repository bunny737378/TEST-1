package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class mcj {
    public static final lcj Companion = new lcj();
    public static final zj7[] b = {e77.H(ip7.t, new avi(15))};
    public final Map a;

    public /* synthetic */ mcj(int i, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mcj) && e77.i(this.a, ((mcj) obj).a);
    }

    public final int hashCode() {
        Map map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "WetrakrCalendarShows(days=" + this.a + ")";
    }
}
