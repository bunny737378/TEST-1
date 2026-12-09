package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class mla {
    public final String a;
    public final Map b;

    public mla(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mla)) {
            return false;
        }
        mla mlaVar = (mla) obj;
        return e77.i(this.a, mlaVar.a) && this.b.equals(mlaVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Placements(fallbackOfferingId=" + this.a + ", offeringIdsByPlacement=" + this.b + ')';
    }
}
