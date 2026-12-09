package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tu1 {
    public final maa a;

    public tu1(maa maaVar) {
        this.a = maaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tu1) && e77.i(this.a, ((tu1) obj).a);
    }

    public final int hashCode() {
        maa maaVar = this.a;
        if (maaVar != null) {
            return maaVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "ReadResult(request=null, response=" + this.a + ")";
    }
}
