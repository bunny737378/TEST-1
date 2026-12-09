package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pn9 {
    public static final on9 Companion = new on9();
    public final int a;
    public final int b;

    public /* synthetic */ pn9(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, nn9.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn9)) {
            return false;
        }
        pn9 pn9Var = (pn9) obj;
        return this.a == pn9Var.a && this.b == pn9Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "MirrorPlacement(season=", ", episode=", ")");
    }

    public pn9(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
