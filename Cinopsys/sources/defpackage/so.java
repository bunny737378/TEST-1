package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class so implements gq {
    public final to a;
    public final xo b;
    public final String c;
    public final Map d;

    public so(to toVar, xo xoVar, String str) {
        str.getClass();
        this.a = toVar;
        this.b = xoVar;
        this.c = str;
        this.d = jk8.S(new k3b("action", toVar.q), new k3b("media_type", xoVar.q), new k3b("trakt_id", str));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so)) {
            return false;
        }
        so soVar = (so) obj;
        return this.a == soVar.a && this.b == soVar.b && e77.i(this.c, soVar.c);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "content_action";
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentAction(action=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", backendId=");
        return tb2.q(sb, this.c, ")");
    }
}
