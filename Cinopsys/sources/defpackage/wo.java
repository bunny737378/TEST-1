package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wo implements gq {
    public final xo a;
    public final String b;
    public final ro c;
    public final Map d;

    public wo(xo xoVar, String str, ro roVar) {
        str.getClass();
        roVar.getClass();
        this.a = xoVar;
        this.b = str;
        this.c = roVar;
        this.d = jk8.S(new k3b("media_type", xoVar.q), new k3b("trakt_id", str), new k3b("source", roVar.q));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo)) {
            return false;
        }
        wo woVar = (wo) obj;
        return this.a == woVar.a && e77.i(this.b, woVar.b) && this.c == woVar.c;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "item_click";
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ItemClick(mediaType=" + this.a + ", backendId=" + this.b + ", source=" + this.c + ")";
    }
}
