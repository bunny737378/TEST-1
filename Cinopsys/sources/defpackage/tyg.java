package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class tyg implements e50 {
    public static final tyg t = new tyg(null);
    public final String q;

    public /* synthetic */ tyg(String str) {
        this.q = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tyg) {
            return dtk.i(this.q, ((tyg) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.q});
    }
}
