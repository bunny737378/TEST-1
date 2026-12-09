package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zl2 {
    public static final yl2 Companion = new yl2();
    public final String a;

    public /* synthetic */ zl2(String str) {
        this.a = str;
    }

    public static final /* synthetic */ zl2 a(String str) {
        return new zl2(str);
    }

    public static void b(String str) {
        str.getClass();
    }

    public final /* synthetic */ String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zl2) {
            return e77.i(this.a, ((zl2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bjb.h(')', "ColorAlias(value=", this.a);
    }
}
