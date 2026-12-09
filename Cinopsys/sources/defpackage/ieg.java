package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ieg {
    public final String a;

    public ieg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return e77.i(this.a, ((ieg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.q(new StringBuilder("SubscriberAttributeKey('"), this.a, "')");
    }
}
