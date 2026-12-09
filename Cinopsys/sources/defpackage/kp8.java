package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class kp8 {
    public final int a;
    public final int b;
    public final boolean c;
    public final String d;
    public final Set e;

    public /* synthetic */ kp8(String str, int i) {
        this((i & 1) != 0 ? 0 : 1, (i & 2) != 0 ? 0 : 1, (i & 4) == 0, (i & 8) != 0 ? null : str, tp4.q);
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final boolean d() {
        return this.c;
    }

    public final Set e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp8)) {
            return false;
        }
        kp8 kp8Var = (kp8) obj;
        return this.a == kp8Var.a && this.b == kp8Var.b && this.c == kp8Var.c && e77.i(this.d, kp8Var.d) && e77.i(this.e, kp8Var.e);
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
        String str = this.d;
        return this.e.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "Result(groupsSynced=", ", groupsFailed=", ", needsRetry=");
        bjb.A(", listsActivityAt=", this.d, ", touchedShowIds=", sbS, this.c);
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }

    public kp8(int i, int i2, boolean z, String str, Set set) {
        set.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = str;
        this.e = set;
    }
}
