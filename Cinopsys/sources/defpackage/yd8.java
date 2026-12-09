package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yd8 implements zd8 {
    public static final xd8 Companion = new xd8();
    public final String a;

    public /* synthetic */ yd8(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yd8) {
            return this.a.equals(((yd8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bjb.h(')', "Text(value=", this.a);
    }
}
