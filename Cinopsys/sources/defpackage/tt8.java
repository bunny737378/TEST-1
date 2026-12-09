package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class tt8 {
    public final int a;
    public final boolean b;
    public final Set c;
    public final int d;
    public final List e;

    public tt8(int i, Set set, int i2, ArrayList arrayList, int i3) {
        boolean z = (i3 & 2) == 0;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        List list = (i3 & 16) != 0 ? mp4.q : arrayList;
        set.getClass();
        list.getClass();
        this.a = i;
        this.b = z;
        this.c = set;
        this.d = i2;
        this.e = list;
    }

    public final boolean a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final Set d() {
        return this.c;
    }

    public final List e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt8)) {
            return false;
        }
        tt8 tt8Var = (tt8) obj;
        return this.a == tt8Var.a && this.b == tt8Var.b && this.c.equals(tt8Var.c) && this.d == tt8Var.d && this.e.equals(tt8Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.b(this.d, (this.c.hashCode() + tb2.d(Integer.hashCode(this.a) * 31, 31, this.b)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(rows=");
        sb.append(this.a);
        sb.append(", requiresFullSync=");
        sb.append(this.b);
        sb.append(", touchedShowIds=");
        sb.append(this.c);
        sb.append(", skippedRemovals=");
        sb.append(this.d);
        sb.append(", watchedActionAts=");
        return ee6.i(")", sb, this.e);
    }
}
