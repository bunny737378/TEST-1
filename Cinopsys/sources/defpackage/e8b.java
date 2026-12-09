package defpackage;

import android.graphics.Color;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class e8b {
    public final String a;
    public final Color b;

    public e8b(String str) {
        str.getClass();
        Color colorValueOf = Build.VERSION.SDK_INT >= 26 ? Color.valueOf(mn2.a(str)) : null;
        this.a = str;
        this.b = colorValueOf;
        mn2.a(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8b)) {
            return false;
        }
        e8b e8bVar = (e8b) obj;
        return e77.i(this.a, e8bVar.a) && e77.i(this.b, e8bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Color color = this.b;
        return iHashCode + (color == null ? 0 : color.hashCode());
    }

    public final String toString() {
        return "PaywallColor(stringRepresentation=" + this.a + ", underlyingColor=" + this.b + ')';
    }
}
