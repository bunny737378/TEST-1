package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zx7 implements gz7 {
    public final String a;

    public zx7(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zx7) && e77.i(this.a, ((zx7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("MoveSelectedToList(targetListLocalId=", this.a, ")");
    }
}
