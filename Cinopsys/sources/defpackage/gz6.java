package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gz6 {
    public final int a;
    public final int b;
    public final int c;
    public final List d;
    public final List e;
    public final boolean f;
    public final List g;

    public gz6(int i, int i2, int i3, List list, List list2, boolean z, List list3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = list;
        this.e = list2;
        this.f = z;
        this.g = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz6)) {
            return false;
        }
        gz6 gz6Var = (gz6) obj;
        return this.a == gz6Var.a && this.b == gz6Var.b && this.c == gz6Var.c && e77.i(this.d, gz6Var.d) && e77.i(this.e, gz6Var.e) && this.f == gz6Var.f && e77.i(this.g, gz6Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + tb2.d(bjb.f(bjb.f(bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "IncrementalSyncResult(categoriesSynced=", ", categoriesSkipped=", ", categoriesFailed=");
        sbS.append(this.c);
        sbS.append(", errors=");
        sbS.append(this.d);
        sbS.append(", partialFailures=");
        sbS.append(this.e);
        sbS.append(", historyReconcileIncomplete=");
        sbS.append(this.f);
        sbS.append(", categoriesIncomplete=");
        return ee6.i(")", sbS, this.g);
    }

    public /* synthetic */ gz6(int i, int i2, List list, List list2, boolean z, int i3) {
        this(0, i, i2, list, list2, (i3 & 32) != 0 ? false : z, mp4.q);
    }
}
