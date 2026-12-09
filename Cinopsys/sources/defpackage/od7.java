package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class od7 {
    public final KeyEvent a;

    public final boolean equals(Object obj) {
        if (obj instanceof od7) {
            return e77.i(this.a, ((od7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ")";
    }
}
