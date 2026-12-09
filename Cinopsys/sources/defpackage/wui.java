package defpackage;

import j$.time.ZoneOffset;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class wui implements Serializable {
    public static final vui Companion = new vui();
    public static final wui t;
    public final ZoneOffset q;

    static {
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        zoneOffset.getClass();
        t = new wui(zoneOffset);
    }

    public wui(ZoneOffset zoneOffset) {
        zoneOffset.getClass();
        this.q = zoneOffset;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wui) {
            return e77.i(this.q, ((wui) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        String string = this.q.toString();
        string.getClass();
        return string;
    }
}
