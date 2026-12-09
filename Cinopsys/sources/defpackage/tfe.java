package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class tfe {
    public static final sfe Companion = new sfe();
    public static final zj7[] b = {e77.H(ip7.t, new s1e((byte) 4))};
    public final Map a;

    public /* synthetic */ tfe(int i, Map map) {
        if ((i & 1) == 0) {
            this.a = np4.q;
        } else {
            this.a = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tfe) && e77.i(this.a, ((tfe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SettingsBackup(values=" + this.a + ")";
    }

    public tfe(zi8 zi8Var) {
        this.a = zi8Var;
    }
}
