package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z56 {
    public final long a;
    public final List b;
    public final float c;
    public final boolean d;

    public z56(long j, List list, float f, boolean z) {
        this.a = j;
        this.b = list;
        this.c = f;
        this.d = z;
    }

    public final long a(float f, float f2, long j) {
        long jY = bf3.y(f, f2, j, this.a, this.d);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            jY = ick.K(bf3.e(jY), bf3.e(((wl2) it.next()).a), this.c, this.d) << 32;
        }
        return jY;
    }
}
