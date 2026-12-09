package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w06 {
    public final List a;
    public final boolean b;

    public w06(List list, boolean z) {
        list.getClass();
        this.a = list;
        this.b = z;
    }

    public final boolean a() {
        boolean z = this.b;
        List list = this.a;
        if (!z && list.isEmpty()) {
            return false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!dtk.j(((u06) it.next()).b)) {
                    return false;
                }
            }
        }
        Long lB = b();
        return lB != null && lB.longValue() <= 16777216;
    }

    public final Long b() {
        Iterator it = this.a.iterator();
        long j = 0;
        while (it.hasNext()) {
            long j2 = ((u06) it.next()).b;
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            if (i <= 0 || i2 <= 0) {
                return null;
            }
            long j3 = ((long) i) * ((long) i2);
            if (Long.MAX_VALUE - j < j3) {
                return null;
            }
            j += j3;
        }
        return Long.valueOf(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w06)) {
            return false;
        }
        w06 w06Var = (w06) obj;
        return e77.i(this.a, w06Var.a) && this.b == w06Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GlassRetainedLayerPlan(layers=" + this.a + ", allowsEmpty=" + this.b + ")";
    }
}
