package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tn9 {
    public static final sn9 Companion = new sn9();
    public final int a;
    public final int b;
    public final int c;

    public /* synthetic */ tn9(int i, int i2, int i3, int i4) {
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

    public static tn9 a(tn9 tn9Var, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = tn9Var.a;
        }
        if ((i4 & 2) != 0) {
            i2 = tn9Var.b;
        }
        if ((i4 & 4) != 0) {
            i3 = tn9Var.c;
        }
        tn9Var.getClass();
        return new tn9(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn9)) {
            return false;
        }
        tn9 tn9Var = (tn9) obj;
        return this.a == tn9Var.a && this.b == tn9Var.b && this.c == tn9Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "MirrorProgress(processed=", ", recorded=", ", already="), this.c, ")");
    }

    public tn9(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
