package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j42 {
    public static final i42 b = new i42();
    public final Object a;

    public /* synthetic */ j42(Object obj) {
        this.a = obj;
    }

    public static final Object a(Object obj) {
        if (obj instanceof i42) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j42) {
            return e77.i(this.a, ((j42) obj).a);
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
        Object obj = this.a;
        if (obj instanceof h42) {
            return ((h42) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
