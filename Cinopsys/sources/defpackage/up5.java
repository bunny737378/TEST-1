package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class up5 implements wa9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;

    public up5(int i, float f) {
        this.a = i;
        this.b = f;
    }

    @Override // defpackage.wa9
    public final xa9 b(final ab9 ab9Var, List list, long j) {
        Object next;
        list.getClass();
        int size = list.size();
        int i = this.a;
        Object next2 = null;
        if (size != (i << 1)) {
            ds.r("Check failed.");
            return null;
        }
        b9e b9eVarX = d9e.X(new df0(list, (byte) 1), i);
        b9e b9eVarP = d9e.P(new df0(list, (byte) 1), i);
        long j2 = j;
        final List listZ = d9e.Z(new hgi(b9eVarX, new xa(j2, (byte) 6)));
        Iterator it = listZ.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i2 = ((lib) next).q;
                while (true) {
                    Object next3 = it.next();
                    int i3 = ((lib) next3).q;
                    if (i2 < i3) {
                        next = next3;
                        i2 = i3;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    j2 = j;
                }
            }
        } else {
            next = null;
        }
        next.getClass();
        final lib libVar = (lib) next;
        int iH = g63.h(j2) - libVar.q;
        int i4 = 0;
        final List listZ2 = d9e.Z(new hgi(b9eVarP, new xa(g63.a(j2, 0, iH < 0 ? 0 : iH, 0, 0, 13), (byte) 7)));
        Iterator it2 = listZ2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                int i5 = ((lib) next2).q;
                do {
                    Object next4 = it2.next();
                    int i6 = ((lib) next4).q;
                    if (i5 < i6) {
                        next2 = next4;
                        i5 = i6;
                    }
                } while (it2.hasNext());
            }
        }
        next2.getClass();
        int i7 = libVar.q + ((lib) next2).q;
        Iterator it3 = listZ2.iterator();
        int i8 = 0;
        while (it3.hasNext()) {
            i8 += ((lib) it3.next()).t;
        }
        int size2 = listZ2.size() - 1;
        float f = this.b;
        int iN0 = (ab9Var.N0(f) * size2) + i8;
        Iterator it4 = listZ.iterator();
        while (it4.hasNext()) {
            i4 += ((lib) it4.next()).t;
        }
        int iMax = Math.max(iN0, (ab9Var.N0(f) * (listZ.size() - 1)) + i4);
        final int i9 = this.a;
        final float f2 = this.b;
        return ab9Var.a0(i7, iMax, np4.q, new gt5() { // from class: tp5
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kib kibVar = (kib) obj;
                kibVar.getClass();
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    lib libVar2 = (lib) listZ.get(i11);
                    lib libVar3 = (lib) listZ2.get(i11);
                    int iN1 = kibVar.N0(f2) + Math.max(libVar2.t, libVar3.t);
                    long jD = (((long) lra.d(1.0f, ab9Var.getLayoutDirection() == eh7.q ? 1.0f : -1.0f, 0.0f)) << 32) | (((long) Math.round(0.0f)) & 4294967295L);
                    kib.m(kibVar, libVar2, (int) (jD >> 32), ((int) (jD & 4294967295L)) + i10);
                    kib.m(kibVar, libVar3, libVar.q, i10);
                    i10 += iN1;
                }
                return woi.a;
            }
        });
    }
}
