package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class add {
    public final List a;
    public final sch b;
    public final List c;
    public final Set d;
    public final gfg e;
    public final boolean f;

    public add(gfg gfgVar, sch schVar, List list, List list2, Set set, boolean z) {
        this.a = list;
        this.b = schVar;
        this.c = list2;
        this.d = set;
        this.e = gfgVar;
        this.f = z;
    }

    public static add a(add addVar, ArrayList arrayList, sch schVar, List list, Set set, gfg gfgVar, int i) {
        List list2 = arrayList;
        if ((i & 1) != 0) {
            list2 = addVar.a;
        }
        List list3 = list2;
        if ((i & 2) != 0) {
            schVar = addVar.b;
        }
        sch schVar2 = schVar;
        if ((i & 4) != 0) {
            list = addVar.c;
        }
        List list4 = list;
        if ((i & 8) != 0) {
            set = addVar.d;
        }
        Set set2 = set;
        if ((i & 16) != 0) {
            gfgVar = addVar.e;
        }
        gfg gfgVar2 = gfgVar;
        boolean z = (i & 32) != 0 ? addVar.f : true;
        addVar.getClass();
        set2.getClass();
        return new add(gfgVar2, schVar2, list3, list4, set2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof add)) {
            return false;
        }
        add addVar = (add) obj;
        return this.a.equals(addVar.a) && e77.i(this.b, addVar.b) && this.c.equals(addVar.c) && this.d.equals(addVar.d) && e77.i(this.e, addVar.e) && this.f == addVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        sch schVar = this.b;
        int iHashCode2 = (this.d.hashCode() + bjb.f((iHashCode + (schVar == null ? 0 : schVar.hashCode())) * 31, 31, this.c)) * 31;
        gfg gfgVar = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode2 + (gfgVar != null ? gfgVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Catalog(tips=" + this.a + ", lifetime=" + this.b + ", subscriptions=" + this.c + ", owned=" + this.d + ", activeSubscription=" + this.e + ", loaded=" + this.f + ")";
    }
}
