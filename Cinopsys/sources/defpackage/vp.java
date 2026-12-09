package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vp implements gq {
    public final String a;
    public final boolean b;
    public final Map c;

    public vp(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = jk8.S(new k3b("source", str), new k3b("premium_mode", String.valueOf(z)));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vp)) {
            return false;
        }
        vp vpVar = (vp) obj;
        return e77.i(this.a, vpVar.a) && this.b == vpVar.b;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "support_screen_opened";
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SupportScreenOpened(source=" + this.a + ", isPremiumMode=" + this.b + ")";
    }
}
