package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rj0 {
    public final Object a;

    public /* synthetic */ rj0(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rj0) {
            return e77.i(this.a, ((rj0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return bjb.m(this.a, "AsyncTypefaceResult(result=", ")");
    }
}
