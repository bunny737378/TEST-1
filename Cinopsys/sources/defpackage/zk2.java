package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zk2 {
    public final int a;
    public final int b;

    public zk2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk2)) {
            return false;
        }
        zk2 zk2Var = (zk2) obj;
        return this.a == zk2Var.a && this.b == zk2Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "CollectionInfo(rowCount=", ", columnCount=", ")");
    }
}
