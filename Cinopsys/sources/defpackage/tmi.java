package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class tmi {
    public static final nmi Companion = new nmi();
    public static final zj7[] e = {null, null, null, e77.H(ip7.t, new wwh(20))};
    public final mmi a;
    public final Map b;
    public final smi c;
    public final Map d;

    public /* synthetic */ tmi(int i, mmi mmiVar, Map map, smi smiVar, Map map2) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, yli.a.e());
            throw null;
        }
        this.a = mmiVar;
        this.b = map;
        this.c = smiVar;
        if ((i & 8) == 0) {
            this.d = np4.q;
        } else {
            this.d = map2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tmi)) {
            return false;
        }
        tmi tmiVar = (tmi) obj;
        return e77.i(this.a, tmiVar.a) && e77.i(this.b, tmiVar.b) && e77.i(this.c, tmiVar.c) && e77.i(this.d, tmiVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + bvc.f(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "UiConfig(app=" + this.a + ", localizations=" + this.b + ", variableConfig=" + this.c + ", customVariables=" + this.d + ')';
    }
}
