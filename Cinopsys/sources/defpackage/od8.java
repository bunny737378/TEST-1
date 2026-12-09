package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class od8 {
    public static final nd8 Companion = new nd8();
    public final String a;

    public /* synthetic */ od8(String str) {
        this.a = str;
    }

    public static String a(String str) {
        return bjb.h(')', "LocaleId(value=", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof od8) {
            return e77.i(this.a, ((od8) obj).a);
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
