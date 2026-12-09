package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dp implements gq {
    public final cp a;
    public final int b;
    public final Map c;

    public dp(cp cpVar, int i) {
        this.a = cpVar;
        this.b = i;
        this.c = jk8.S(new k3b("media_type", cpVar.q), new k3b("rating", String.valueOf(i)));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp)) {
            return false;
        }
        dp dpVar = (dp) obj;
        return this.a == dpVar.a && this.b == dpVar.b;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "rate_content";
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RateContent(mediaType=" + this.a + ", rating=" + this.b + ")";
    }
}
