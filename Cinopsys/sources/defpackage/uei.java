package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uei {
    public static final tei Companion = new tei();
    public static final zj7[] b = {e77.H(ip7.t, new wwh(17))};
    public final Map a;

    public /* synthetic */ uei(int i, Map map) {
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
        return (obj instanceof uei) && e77.i(this.a, ((uei) obj).a);
    }

    public final int hashCode() {
        Map map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "TraktUserImages(avatar=" + this.a + ")";
    }

    public uei(Map map) {
        this.a = map;
    }
}
