package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class lz4 {
    public final String a;
    public final long b;
    public final Map c;

    public lz4(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz4)) {
            return false;
        }
        lz4 lz4Var = (lz4) obj;
        return this.a.equals(lz4Var.a) && this.b == lz4Var.b && e77.i(this.c, lz4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.a + ", timestamp=" + this.b + ", additionalCustomKeys=" + this.c + ')';
    }
}
