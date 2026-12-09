package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class saa {
    public static final raa Companion = new raa();
    public final int a;
    public final int b;
    public final int c;

    public /* synthetic */ saa(int i, int i2, int i3, int i4) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof saa)) {
            return false;
        }
        saa saaVar = (saa) obj;
        return this.a == saaVar.a && this.b == saaVar.b && this.c == saaVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "NetworkStats(friends=", ", followers=", ", following="), this.c, ")");
    }
}
