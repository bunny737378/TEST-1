package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class nu3 implements ym2 {
    public final long a;
    public final long b;

    public nu3(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.ym2
    public final long a(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32 ? this.b : this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu3)) {
            return false;
        }
        nu3 nu3Var = (nu3) obj;
        return ili.a(this.a, nu3Var.a) && ili.a(this.b, nu3Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DayNightColorProvider(day=" + ((Object) wl2.i(this.a)) + ", night=" + ((Object) wl2.i(this.b)) + ')';
    }
}
