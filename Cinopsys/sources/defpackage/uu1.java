package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uu1 {
    public static final uu1 b = new uu1();
    public final maa a;

    public uu1() {
        this.a = null;
    }

    public final maa a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uu1) {
            return e77.i(this.a, ((uu1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        maa maaVar = this.a;
        if (maaVar != null) {
            return maaVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.a + ")";
    }

    public uu1(maa maaVar) {
        this.a = maaVar;
    }
}
