package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dwj {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;

    public /* synthetic */ dwj(int i, int i2, int i3, int i4, int i5, int i6) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 32) != 0 ? 0 : i5, (i6 & 16) == 0);
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.f;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dwj)) {
            return false;
        }
        dwj dwjVar = (dwj) obj;
        return this.a == dwjVar.a && this.b == dwjVar.b && this.c == dwjVar.c && this.d == dwjVar.d && this.e == dwjVar.e && this.f == dwjVar.f;
    }

    public final int f() {
        return this.a;
    }

    public final dwj g(dwj dwjVar) {
        dwjVar.getClass();
        return new dwj(this.a + dwjVar.a, this.b + dwjVar.b, this.c + dwjVar.c, this.d + dwjVar.d, this.f + dwjVar.f, this.e || dwjVar.e);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + tb2.d(bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PushTotals(synced=", ", failed=", ", cleanedUp=");
        lra.B(sbS, this.c, ", parked=", this.d, ", rateLimited=");
        sbS.append(this.e);
        sbS.append(", pruned=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }

    public dwj(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
        this.f = i5;
    }
}
