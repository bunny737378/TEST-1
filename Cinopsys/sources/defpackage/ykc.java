package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ykc {
    public final Map a;
    public final boolean b;
    public final boolean c;

    public ykc(Map map, boolean z, boolean z2) {
        this.a = map;
        this.b = z;
        this.c = z2;
    }

    public static ykc a(ykc ykcVar, Map map, boolean z, int i) {
        ykcVar.getClass();
        if ((i & 2) != 0) {
            map = ykcVar.a;
        }
        if ((i & 4) != 0) {
            ykcVar.getClass();
        }
        if ((i & 8) != 0) {
            z = ykcVar.b;
        }
        boolean z2 = (i & 16) != 0 ? ykcVar.c : false;
        ykcVar.getClass();
        map.getClass();
        return new ykc(map, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykc)) {
            return false;
        }
        ykc ykcVar = (ykc) obj;
        return e77.i(this.a, ykcVar.a) && this.b == ykcVar.b && this.c == ykcVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(this.a.hashCode() * 961, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchasesState(allowSharingPlayStoreAccount=null, purchaseCallbacksByProductId=");
        sb.append(this.a);
        sb.append(", deprecatedProductChangeCallback=null, appInBackground=");
        sb.append(this.b);
        sb.append(", firstTimeInForeground=");
        return bvc.l(sb, this.c, ')');
    }

    public /* synthetic */ ykc() {
        this(np4.q, true, true);
    }
}
