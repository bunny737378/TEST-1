package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vkg {
    public static final ukg Companion = new ukg();
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public /* synthetic */ vkg(int i, int i2, int i3, int i4, int i5) {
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
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i5;
        }
    }

    public final int a() {
        return this.d;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkg)) {
            return false;
        }
        vkg vkgVar = (vkg) obj;
        return this.a == vkgVar.a && this.b == vkgVar.b && this.c == vkgVar.c && this.d == vkgVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "SyncCounts(movies=", ", shows=", ", seasons="), this.c, ", episodes=", this.d, ")");
    }
}
