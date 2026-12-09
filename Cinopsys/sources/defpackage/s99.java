package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s99 {
    public static final r99 Companion = new r99();
    public final zs8 a;

    public /* synthetic */ s99(int i, zs8 zs8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = zs8Var;
        }
    }

    public final zs8 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s99) && e77.i(this.a, ((s99) obj).a);
    }

    public final int hashCode() {
        zs8 zs8Var = this.a;
        if (zs8Var == null) {
            return 0;
        }
        return zs8Var.hashCode();
    }

    public final String toString() {
        return "MdblistWriteEcho(ids=" + this.a + ")";
    }
}
