package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tm {
    public static final tm c = new tm(0, 0);
    public static final tm d = new tm(0, 1);
    public static final tm e = new tm(1, 1);
    public static final tm f = new tm(2, 2);
    public final byte a;
    public final int b;

    /* JADX WARN: Multi-variable type inference failed */
    public tm(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!tm.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        tm tmVar = (tm) obj;
        return this.a == tmVar.a && this.b == tmVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Alignment(horizontal=" + ((Object) qm.b(this.a)) + ", vertical=" + ((Object) sm.b(this.b)) + ')';
    }
}
