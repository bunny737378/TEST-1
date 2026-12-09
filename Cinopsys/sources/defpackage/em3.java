package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class em3 {
    public final boolean a;
    public final Set b;
    public final Set c;
    public final Long d;

    public em3(boolean z, Set set, Set set2, Long l) {
        set.getClass();
        this.a = z;
        this.b = set;
        this.c = set2;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof em3)) {
            return false;
        }
        em3 em3Var = (em3) obj;
        return this.a == em3Var.a && e77.i(this.b, em3Var.b) && this.c.equals(em3Var.c) && e77.i(this.d, em3Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31;
        Long l = this.d;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "CustomerSnapshot(proActive=" + this.a + ", activeSubscriptionIds=" + this.b + ", oneTimeProductIds=" + this.c + ", premiumSinceMs=" + this.d + ")";
    }
}
