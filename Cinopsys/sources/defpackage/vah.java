package defpackage;

import j$.time.ZoneId;

/* JADX INFO: loaded from: classes.dex */
public class vah {
    public static final of5 b;
    public final ZoneId a;

    static {
        wui.Companion.getClass();
        wui wuiVar = wui.t;
        ZoneId zoneIdOf = ZoneId.of("UTC");
        zoneIdOf.getClass();
        wuiVar.getClass();
        b = new of5(zoneIdOf);
    }

    public vah(ZoneId zoneId) {
        this.a = zoneId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vah) {
            return this.a.equals(((vah) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String string = this.a.toString();
        string.getClass();
        return string;
    }
}
