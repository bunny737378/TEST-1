package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sm {
    public final int a;

    public /* synthetic */ sm(int i) {
        this.a = i;
    }

    public static final /* synthetic */ sm a(int i) {
        return new sm(i);
    }

    public static String b(int i) {
        return "Vertical(value=" + i + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sm) {
            return this.a == ((sm) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
