package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class en5 {
    public static final dn5 Companion = new dn5();
    public final String a;

    public /* synthetic */ en5(String str) {
        this.a = str;
    }

    public static final /* synthetic */ en5 a(String str) {
        return new en5(str);
    }

    public static void b(String str) {
        str.getClass();
    }

    public static String c(String str) {
        return bjb.h(')', "FontAlias(value=", str);
    }

    public final /* synthetic */ String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof en5) {
            return e77.i(this.a, ((en5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return c(this.a);
    }
}
