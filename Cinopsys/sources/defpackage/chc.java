package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class chc {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final List e;
    public final boolean f;
    public final boolean g;

    public /* synthetic */ chc(int i, int i2, int i3, boolean z, List list, boolean z2, boolean z3, int i4) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? mp4.q : list, (i4 & 32) != 0 ? false : z2, (i4 & 64) != 0 ? false : z3);
    }

    public static chc a(chc chcVar, int i, int i2, ArrayList arrayList, int i3) {
        if ((i3 & 1) != 0) {
            i = chcVar.a;
        }
        int i4 = i;
        int i5 = chcVar.b;
        if ((i3 & 4) != 0) {
            i2 = chcVar.c;
        }
        int i6 = i2;
        boolean z = (i3 & 8) != 0 ? chcVar.d : true;
        List list = arrayList;
        if ((i3 & 16) != 0) {
            list = chcVar.e;
        }
        List list2 = list;
        boolean z2 = chcVar.f;
        boolean z3 = (i3 & 64) != 0 ? chcVar.g : true;
        chcVar.getClass();
        list2.getClass();
        return new chc(i4, i5, i6, z, list2, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chc)) {
            return false;
        }
        chc chcVar = (chc) obj;
        return this.a == chcVar.a && this.b == chcVar.b && this.c == chcVar.c && this.d == chcVar.d && e77.i(this.e, chcVar.e) && this.f == chcVar.f && this.g == chcVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + tb2.d(bjb.f(tb2.d(bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PullResult(categoriesSynced=", ", categoriesSkipped=", ", categoriesFailed=");
        bvc.y(sbS, this.c, ", needsRetry=", this.d, ", partialFailures=");
        sbS.append(this.e);
        sbS.append(", historyReconcileIncomplete=");
        sbS.append(this.f);
        sbS.append(", categoriesIncomplete=");
        return lra.r(sbS, this.g, ")");
    }

    public chc(int i, int i2, int i3, boolean z, List list, boolean z2, boolean z3) {
        list.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = list;
        this.f = z2;
        this.g = z3;
    }
}
