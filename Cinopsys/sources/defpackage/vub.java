package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vub {
    public final int a;
    public final short b;
    public final short c;
    public final int d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public vub(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vub)) {
            return false;
        }
        vub vubVar = (vub) obj;
        return this.a == vubVar.a && this.b == vubVar.b && this.c == vubVar.c && this.d == vubVar.d && this.e == vubVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ProfileFrame(top=", ", bottom=", ", footer=");
        lra.B(sbS, this.c, ", panelTop=", this.d, ", panelBottom=");
        return bjb.r(sbS, this.e, ")");
    }

    public /* synthetic */ vub(int i, int i2, int i3) {
        this(i, i2, i3, -1, -1);
    }
}
