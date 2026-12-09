package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class anj implements cnj {
    public final String a;
    public final long b;
    public final ArrayList c;

    public anj(long j, String str, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        this.a = str;
        this.b = j;
        this.c = arrayList;
    }

    public final long a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final List c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof anj)) {
            return false;
        }
        anj anjVar = (anj) obj;
        return e77.i(this.a, anjVar.a) && this.b == anjVar.b && this.c.equals(anjVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Ready(listLocalId=" + this.a + ", listId=" + this.b + ", rows=" + this.c + ")";
    }
}
