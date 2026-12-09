package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q1a {
    public final bm2 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public q1a(bm2 bm2Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int iG;
        int i5;
        this.a = bm2Var;
        this.b = i;
        if (g63.j(j) != 0 || g63.i(j) != 0) {
            k17.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) bm2Var.v;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= size) {
                i3 = 0;
                z = false;
                break;
            }
            p3b p3bVar = (p3b) arrayList2.get(i6);
            dw dwVar = p3bVar.a;
            int iH = g63.h(j);
            if (g63.c(j)) {
                i4 = i6;
                iG = g63.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i4 = i6;
                iG = g63.g(j);
            }
            i3 = 0;
            zv zvVar = new zv(dwVar, this.b - i7, i2, h63.b(0, iH, 0, iG, 5));
            float f2 = zvVar.f + f;
            s4h s4hVar = zvVar.d;
            int i8 = i7 + s4hVar.g;
            arrayList.add(new o3b(zvVar, p3bVar.b, p3bVar.c, i7, i8, f, f2));
            if (!s4hVar.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != bn1.G((ArrayList) this.a.v)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = f2;
            }
            z = true;
            i7 = i8;
            f = f2;
            break;
        }
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = g63.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            o3b o3bVar = (o3b) arrayList.get(i9);
            List list = o3bVar.a.i;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                b1d b1dVar = (b1d) list.get(i10);
                arrayList4.add(b1dVar != null ? o3bVar.a(b1dVar) : null);
            }
            vl2.x0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.u).size()) {
            int size4 = ((List) this.a.u).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = ql2.f1(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public final void a(long j, float[] fArr) {
        j(h5h.g(j));
        k(h5h.f(j));
        m1d m1dVar = new m1d();
        m1dVar.q = 0;
        d26.x(this.h, j, new wo7(j, fArr, m1dVar, new l1d()));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        return o3bVar.a.d(i - o3bVar.d) + o3bVar.f;
    }

    public final int c(int i, boolean z) {
        int iE;
        l(i);
        ArrayList arrayList = this.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        zv zvVar = o3bVar.a;
        int i2 = i - o3bVar.d;
        s4h s4hVar = zvVar.d;
        if (z) {
            Layout layout = s4hVar.f;
            ThreadLocal threadLocal = x4h.a;
            if (layout.getEllipsisCount(i2) <= 0 || s4hVar.b != TextUtils.TruncateAt.END) {
                iE = s4hVar.c().k(i2);
            } else {
                iE = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iE = s4hVar.e(i2);
        }
        return iE + o3bVar.b;
    }

    public final int d(int i) {
        int iU;
        int length = ((b40) this.a.t).t.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iU = arrayList.size() - 1;
        } else {
            iU = i < 0 ? 0 : d26.u(i, arrayList);
        }
        o3b o3bVar = (o3b) arrayList.get(iU);
        return o3bVar.a.d.f(o3bVar.c(i)) + o3bVar.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        o3b o3bVar = (o3b) arrayList.get(d26.w(arrayList, f));
        int i = o3bVar.c - o3bVar.b;
        int i2 = o3bVar.d;
        if (i == 0) {
            return i2;
        }
        zv zvVar = o3bVar.a;
        float f2 = f - o3bVar.f;
        s4h s4hVar = zvVar.d;
        int i3 = (int) (f2 - zvVar.h);
        int i4 = s4hVar.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = s4hVar.f.getLineForVertical(i3 - s4hVar.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        l(i);
        ArrayList arrayList = this.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(i, arrayList));
        return o3bVar.a.f(i - o3bVar.d) + o3bVar.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        o3b o3bVar = (o3b) arrayList.get(d26.w(arrayList, fIntBitsToFloat));
        int i2 = o3bVar.c;
        int i3 = o3bVar.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        zv zvVar = o3bVar.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - o3bVar.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        s4h s4hVar = zvVar.d;
        int lineForVertical = s4hVar.f.getLineForVertical(((int) (Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) - zvVar.h)) - s4hVar.h);
        int i4 = s4hVar.g;
        Layout layout = s4hVar.f;
        if (lineForVertical >= i4) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (s4hVar.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(b1d b1dVar, int i, vm4 vm4Var) {
        long jB;
        long j;
        float f = b1dVar.b;
        ArrayList arrayList = this.h;
        int iW = d26.w(arrayList, f);
        float f2 = ((o3b) arrayList.get(iW)).g;
        float f3 = b1dVar.d;
        if (f2 >= f3 || iW == arrayList.size() - 1) {
            o3b o3bVar = (o3b) arrayList.get(iW);
            return o3bVar.b(o3bVar.a.g(b1dVar.m(((long) Float.floatToRawIntBits(-o3bVar.f)) & 4294967295L), i, vm4Var), true);
        }
        int iW2 = d26.w(arrayList, f3);
        long jB2 = h5h.b;
        while (true) {
            jB = h5h.b;
            if (!h5h.c(jB2, jB) || iW > iW2) {
                break;
            }
            o3b o3bVar2 = (o3b) arrayList.get(iW);
            jB2 = o3bVar2.b(o3bVar2.a.g(b1dVar.m(((long) Float.floatToRawIntBits(-o3bVar2.f)) & 4294967295L), i, vm4Var), true);
            iW++;
        }
        if (h5h.c(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = h5h.b;
            if (!h5h.c(jB, j) || iW > iW2) {
                break;
            }
            o3b o3bVar3 = (o3b) arrayList.get(iW2);
            jB = o3bVar3.b(o3bVar3.a.g(b1dVar.m(((long) Float.floatToRawIntBits(-o3bVar3.f)) & 4294967295L), i, vm4Var), true);
            iW2--;
        }
        return h5h.c(jB, j) ? jB2 : ual.c((int) (jB2 >> 32), (int) (jB & 4294967295L));
    }

    public final void i(my1 my1Var, long j, wie wieVar, j0h j0hVar, qh4 qh4Var) {
        my1Var.j();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            o3b o3bVar = (o3b) arrayList.get(i);
            o3bVar.a.j(my1Var, j, wieVar, j0hVar, qh4Var);
            my1Var.p(0.0f, o3bVar.a.f);
        }
        my1Var.q();
    }

    public final void j(int i) {
        b40 b40Var = (b40) this.a.t;
        if (i < 0 || i >= b40Var.t.length()) {
            k17.a("offset(" + i + ") is out of bounds [0, " + b40Var.t.length() + ")");
        }
    }

    public final void k(int i) {
        b40 b40Var = (b40) this.a.t;
        if (i < 0 || i > b40Var.t.length()) {
            k17.a("offset(" + i + ") is out of bounds [0, " + b40Var.t.length() + "]");
        }
    }

    public final void l(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        k17.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }
}
