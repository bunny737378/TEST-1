package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class cbd implements ym2 {
    public final int a;

    public cbd(int i) {
        this.a = i;
    }

    @Override // defpackage.ym2
    public final long a(Context context) {
        return ((long) context.getColor(this.a)) << 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cbd) && this.a == ((cbd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return cg5.o(new StringBuilder("ResourceColorProvider(resId="), this.a, ')');
    }
}
