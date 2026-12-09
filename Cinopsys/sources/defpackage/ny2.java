package defpackage;

import defpackage.c5b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ny2<T extends c5b> {
    public static final bx2 Companion = new bx2();
    public static final zj7[] c = {e77.H(ip7.t, new fd2(13)), null};
    public static final zlb d;
    public final List a;
    public final c5b b;

    static {
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.components.common.ComponentOverride", null, 2);
        zlbVar.l("conditions", false);
        zlbVar.l("properties", false);
        d = zlbVar;
    }

    public /* synthetic */ ny2(int i, List list, c5b c5bVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, d);
            throw null;
        }
        this.a = list;
        this.b = c5bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ny2)) {
            return false;
        }
        ny2 ny2Var = (ny2) obj;
        return e77.i(this.a, ny2Var.a) && e77.i(this.b, ny2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ComponentOverride(conditions=" + this.a + ", properties=" + this.b + ')';
    }
}
