package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ux6 extends qx6 {
    public final k2d c() {
        k2d k2dVar;
        Object[] objArrCopyOf = this.a;
        int i = this.b;
        l5a l5aVar = l5a.q;
        if (i == 0) {
            k2dVar = vx6.r(l5aVar);
        } else {
            zsk.p(i, objArrCopyOf);
            Arrays.sort(objArrCopyOf, 0, i, l5aVar);
            int i2 = 1;
            for (int i3 = 1; i3 < i; i3++) {
                Object obj = objArrCopyOf[i3];
                if (l5aVar.compare(obj, objArrCopyOf[i2 - 1]) != 0) {
                    objArrCopyOf[i2] = obj;
                    i2++;
                }
            }
            Arrays.fill(objArrCopyOf, i2, i, (Object) null);
            if (i2 < objArrCopyOf.length / 2) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
            }
            k2dVar = new k2d(nx6.m(i2, objArrCopyOf), l5aVar);
        }
        this.b = k2dVar.y.size();
        this.c = true;
        return k2dVar;
    }
}
