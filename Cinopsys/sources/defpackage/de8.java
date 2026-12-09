package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class de8 {
    public static final ce8 Companion = new ce8();
    public final String a;

    public /* synthetic */ de8(String str) {
        this.a = str;
    }

    public static String a(String str) {
        return bjb.h(')', "LocalizationKey(value=", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof de8) {
            return e77.i(this.a, ((de8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a(this.a);
    }
}
