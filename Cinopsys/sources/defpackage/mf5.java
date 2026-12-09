package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class mf5 implements ym2 {
    public final long a;

    public mf5(long j) {
        this.a = j;
    }

    @Override // defpackage.ym2
    public final long a(Context context) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mf5) && ili.a(this.a, ((mf5) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "FixedColorProvider(color=" + ((Object) wl2.i(this.a)) + ')';
    }
}
