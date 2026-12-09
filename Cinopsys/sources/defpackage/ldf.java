package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ldf {
    public final int a;
    public final int b;
    public final boolean c;

    public ldf(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ldf)) {
            return false;
        }
        ldf ldfVar = (ldf) obj;
        return this.a == ldfVar.a && this.b == ldfVar.b && this.c == ldfVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return lra.r(cg5.s(this.a, this.b, "OpResult(synced=", ", failed=", ", rateLimited="), this.c, ")");
    }

    public /* synthetic */ ldf(int i, int i2) {
        this(i, i2, false);
    }
}
