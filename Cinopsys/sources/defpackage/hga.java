package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class hga {
    public final List a;
    public final List b;
    public final Set c;

    public hga(List list, List list2, Set set) {
        list.getClass();
        this.a = list;
        this.b = list2;
        this.c = set;
    }

    public final List a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final Set c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hga)) {
            return false;
        }
        hga hgaVar = (hga) obj;
        return e77.i(this.a, hgaVar.a) && this.b.equals(hgaVar.b) && this.c.equals(hgaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("NotificationCandidates(movies=", ", episodes=", ", onHoldShowIds=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(")");
        return sbK.toString();
    }
}
