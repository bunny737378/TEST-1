package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qv4 implements yu1 {
    public final Object q;
    public final Object t;
    public final Object u;
    public Object v;
    public Object w;

    public qv4(Layout layout) {
        this.q = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iT0 = xcg.T0(((Layout) this.q).getText(), '\n', length, 4);
            length = iT0 < 0 ? ((Layout) this.q).getText().length() : iT0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.q).getText().length());
        this.t = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.u = arrayList2;
        this.v = new boolean[((ArrayList) this.t).size()];
        ((ArrayList) this.t).size();
    }

    @Override // defpackage.yu1
    public final int C(int i, int i2) {
        iv ivVar = (iv) this.u;
        if (i2 < ((int[]) i().i.u).length) {
            return -1;
        }
        int iF = ivVar.f(i2, i);
        if (iF != -1) {
            if (V(iF)) {
                ivVar.p(iF, -2);
                return iF;
            }
            if (ivVar.i(iF) == -1) {
                ivVar.p(iF, i);
            }
            return iF;
        }
        int i3 = i2 - 1;
        if (i3 < 0) {
            i3 = 0;
        }
        if (V(i3)) {
            ivVar.p(i3, -2);
            return i3;
        }
        if (ivVar.i(i3) == -1) {
            ivVar.p(i3, i);
        }
        return i3;
    }

    @Override // defpackage.yu1
    public final void K(int[] iArr) {
        k2a.L(i(), iArr, p());
    }

    @Override // defpackage.yu1
    public final List L(int i, int i2, gt5 gt5Var) {
        int length;
        int i3;
        yo7 yo7VarI = i();
        ym7 ym7Var = (ym7) this.q;
        boolean zBooleanValue = ((Boolean) ((ro7) this.t).b()).booleanValue();
        ztk ztkVar = yo7VarI.j;
        j27 j27Var = yo7VarI.i;
        if (ztkVar.C(i2)) {
            length = ((int[]) j27Var.u).length;
            i = 0;
        } else {
            length = 1;
        }
        if (length == 1) {
            i3 = ((int[]) j27Var.u)[i];
        } else {
            int[] iArr = (int[]) j27Var.t;
            int i4 = iArr[i];
            int i5 = (i + length) - 1;
            i3 = (iArr[i5] + ((int[]) j27Var.u)[i5]) - i4;
        }
        return bn1.N(ym7Var.a(i2, yo7VarI.v == dsa.q ? ual.D(i3) : ual.C(i3), zBooleanValue, new fu6((Object) gt5Var, (Object) yo7VarI, (byte) 9)));
    }

    @Override // defpackage.yu1
    public final int N() {
        return i().n.size();
    }

    @Override // defpackage.yu1
    public final void R(int[] iArr) {
        int[] iArr2 = i().b;
        int length = iArr2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            iArr[i2] = iArr2[i];
            i++;
            i2++;
        }
    }

    @Override // defpackage.yu1
    public final Object U(int i) {
        return ((ap7) i().n.get(i)).b;
    }

    @Override // defpackage.yu1
    public final boolean V(int i) {
        return i().j.C(i);
    }

    @Override // defpackage.yu1
    public final int W() {
        return ((ap7) ql2.K0(i().n)).a;
    }

    @Override // defpackage.yu1
    public final boolean a() {
        return !i().n.isEmpty();
    }

    @Override // defpackage.yu1
    public final w04 b() {
        return i().k;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    public final Bidi c(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.q;
        ArrayList arrayList = (ArrayList) this.t;
        ArrayList arrayList2 = (ArrayList) this.u;
        boolean[] zArr = (boolean[]) this.v;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.w;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(o(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.w;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.w = cArr2;
        return bidi;
    }

    public final float d(int i, boolean z) {
        Layout layout = (Layout) this.q;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    @Override // defpackage.yu1
    public final int e() {
        int i = i().m - 1;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final float f(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.q;
        if (!z2) {
            return d(i, z);
        }
        int iD = k2a.D(layout, i, z2);
        int lineStart = layout.getLineStart(iD);
        int lineEnd = layout.getLineEnd(iD);
        if (i != lineStart && i != lineEnd) {
            return d(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return d(i, z);
        }
        int iM = m(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(o(iM))) == -1;
        int iQ = q(lineEnd, lineStart);
        int iO = o(iM);
        int i4 = lineStart - iO;
        int i5 = iQ - iO;
        Bidi bidiC = c(iM);
        Bidi bidiCreateLineBidi = bidiC != null ? bidiC.createLineBidi(i4, i5) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(iD) : layout.getLineRight(iD);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        gh7[] gh7VarArr = new gh7[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            gh7VarArr[i6] = new gh7(bidiCreateLineBidi.getRunStart(i6) + lineStart, bidiCreateLineBidi.getRunLimit(i6) + lineStart, bidiCreateLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) bidiCreateLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, gh7VarArr, 0, runCount);
        if (i == lineStart) {
            int i8 = 0;
            while (true) {
                if (i8 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (gh7VarArr[i8].a == i) {
                    i3 = i8;
                    break;
                }
                i8++;
            }
            boolean z4 = (z || z3 == gh7VarArr[i3].c) ? !z3 : z3;
            if (i3 == 0 && z4) {
                return layout.getLineLeft(iD);
            }
            if (i3 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(gh7VarArr[i3 - 1].a) : layout.getPrimaryHorizontal(gh7VarArr[i3 + 1].a);
            }
            return layout.getLineRight(iD);
        }
        int iQ2 = i > iQ ? q(i, lineStart) : i;
        int i9 = 0;
        while (true) {
            if (i9 >= runCount) {
                i2 = -1;
                break;
            }
            if (gh7VarArr[i9].b == iQ2) {
                i2 = i9;
                break;
            }
            i9++;
        }
        boolean z5 = (z || z3 == gh7VarArr[i2].c) ? z3 : !z3;
        if (i2 == 0 && z5) {
            return layout.getLineLeft(iD);
        }
        if (i2 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(gh7VarArr[i2 - 1].b) : layout.getPrimaryHorizontal(gh7VarArr[i2 + 1].b);
        }
        return layout.getLineRight(iD);
    }

    @Override // defpackage.yu1
    public final int g(int i) {
        long j = ((ap7) i().n.get(i)).v;
        return (int) (i().v == dsa.q ? j & 4294967295L : j >> 32);
    }

    @Override // defpackage.yu1
    public final int h() {
        yo7 yo7VarI = i();
        yo7 yo7Var = zo7.a;
        dsa dsaVar = yo7VarI.v;
        long j = yo7VarI.o;
        return (int) (dsaVar == dsa.q ? j & 4294967295L : j >> 32);
    }

    public final yo7 i() {
        yo7 yo7Var = (yo7) this.v;
        if (yo7Var != null) {
            return yo7Var;
        }
        e77.X("layoutInfo");
        throw null;
    }

    @Override // defpackage.yu1
    public final void j(int[] iArr) {
        int[] iArr2 = i().a;
        int length = iArr2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            iArr[i2] = iArr2[i];
            i++;
            i2++;
        }
    }

    public final int k(int i) {
        Layout layout = (Layout) this.q;
        return q(layout.getLineEnd(i), layout.getLineStart(i));
    }

    @Override // defpackage.yu1
    public final int l() {
        return ((ap7) ql2.S0(i().n)).a;
    }

    public final int m(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.t;
        int iJ = bn1.j(arrayList, Integer.valueOf(i));
        int i2 = iJ < 0 ? -(iJ + 1) : iJ + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    @Override // defpackage.yu1
    public final int n() {
        return i().m;
    }

    public final int o(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.t).get(i - 1)).intValue();
    }

    public final int[] p() {
        int[] iArr = (int[]) this.w;
        if (iArr != null) {
            if (iArr.length != ((int[]) i().i.u).length) {
                iArr = null;
            }
            if (iArr != null) {
                return iArr;
            }
        }
        int[] iArr2 = new int[((int[]) i().i.u).length];
        this.w = iArr2;
        return iArr2;
    }

    public final int q(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.q).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((cCharAt < 8192 || cCharAt > 8202 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    @Override // defpackage.yu1
    public final int t(int i, int i2) {
        iv ivVar = (iv) this.u;
        int iE = ivVar.e(i2, i);
        if (iE >= ivVar.a + ((int[]) ivVar.b).length) {
            if (V(iE)) {
                i = -2;
            }
            ivVar.p(iE, i);
            return iE;
        }
        if (V(iE)) {
            ivVar.p(iE, -2);
            return iE;
        }
        if (ivVar.i(iE) == -1) {
            ivVar.p(iE, i);
        }
        return iE;
    }

    @Override // defpackage.yu1
    public final int v(int i) {
        return ((ap7) i().n.get(i)).a;
    }

    @Override // defpackage.yu1
    public final int w(int i) {
        return ((ap7) i().n.get(i)).e;
    }

    @Override // defpackage.yu1
    public final void z(int[] iArr) {
        int i;
        k2a.L(i(), p(), iArr);
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            int i5 = i3 + 1;
            if (i4 == Integer.MIN_VALUE || (i = (i4 + i().t) - i().q) < 0) {
                i = 0;
            }
            iArr[i3] = i;
            i2++;
            i3 = i5;
        }
    }

    @Override // defpackage.yu1
    public final int y(int i) {
        return i;
    }

    public /* synthetic */ qv4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.q = obj;
        this.t = obj2;
        this.u = obj3;
        this.v = obj4;
        this.w = obj5;
    }

    public qv4(ym7 ym7Var, ro7 ro7Var, iv ivVar) {
        this.q = ym7Var;
        this.t = ro7Var;
        this.u = ivVar;
    }

    public qv4(String str, k3b k3bVar, String str2, String str3, String str4) {
        this.q = str;
        this.w = k3bVar;
        this.t = str2;
        this.u = str3;
        this.v = str4;
    }

    public qv4(wyg wygVar, String str, String str2, String str3, String str4) {
        this.w = wygVar;
        this.q = str;
        this.t = str2;
        this.u = str3;
        this.v = str4;
    }
}
