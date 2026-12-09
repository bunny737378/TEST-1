package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes2.dex */
public final class yp7 {
    public final lv a;
    public final j27 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public c4h j;
    public u4h k;
    public ana l;
    public b1d m;
    public b1d n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = vl8.a();
    public final Matrix q = new Matrix();

    public yp7(lv lvVar, j27 j27Var) {
        this.a = lvVar;
        this.b = j27Var;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01a7  */
    public final void a() {
        int iG;
        int iF;
        j27 j27Var = this.b;
        InputMethodManager inputMethodManagerU = j27Var.u();
        View view = (View) j27Var.t;
        if (!inputMethodManagerU.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        vl8.e(fArr);
        dh7 dh7Var = (dh7) this.a.z.J.getValue();
        if (dh7Var != null) {
            if (!dh7Var.w()) {
                dh7Var = null;
            }
            if (dh7Var != null) {
                dh7Var.r(fArr);
            }
        }
        b1d b1dVar = this.n;
        b1dVar.getClass();
        float f = -b1dVar.a;
        b1d b1dVar2 = this.n;
        b1dVar2.getClass();
        vl8.i(f, -b1dVar2.b, fArr);
        Matrix matrix = this.q;
        jn4.d0(matrix, fArr);
        c4h c4hVar = this.j;
        c4hVar.getClass();
        long j = c4hVar.b;
        ana anaVar = this.l;
        anaVar.getClass();
        u4h u4hVar = this.k;
        u4hVar.getClass();
        b1d b1dVar3 = this.m;
        b1dVar3.getClass();
        b1d b1dVar4 = this.n;
        b1dVar4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        h5h h5hVar = c4hVar.c;
        int iG2 = h5h.g(j);
        builder.setSelectionRange(iG2, h5h.f(j));
        xad xadVar = xad.t;
        if (z && iG2 >= 0) {
            int iG3 = anaVar.g(iG2);
            b1d b1dVarC = u4hVar.c(iG3);
            float fT = zsk.t(b1dVarC.a, 0.0f, (int) (u4hVar.c >> 32));
            boolean zD0 = xg7.d0(b1dVar3, fT, b1dVarC.b);
            boolean zD1 = xg7.d0(b1dVar3, fT, b1dVarC.d);
            boolean z5 = u4hVar.a(iG3) == xadVar;
            int i = (zD0 || zD1) ? 1 : 0;
            if (!zD0 || !zD1) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f2 = b1dVarC.b;
            float f3 = b1dVarC.d;
            builder.setInsertionMarkerLocation(fT, f2, f3, f3, i);
        }
        if (z2) {
            if (h5hVar != null) {
                long j2 = h5hVar.a;
                iG = h5h.g(j2);
                iF = h5h.f(j2);
            } else {
                iG = -1;
                iF = -1;
            }
            if (iG >= 0 && iG < iF) {
                builder.setComposingText(iG, c4hVar.a.t.subSequence(iG, iF));
                int iG4 = anaVar.g(iG);
                int iG5 = anaVar.g(iF);
                float[] fArr2 = new float[(iG5 - iG4) << 2];
                u4hVar.b.a(ual.c(iG4, iG5), fArr2);
                while (iG < iF) {
                    int iG6 = anaVar.g(iG);
                    int i2 = (iG6 - iG4) << 2;
                    float f4 = fArr2[i2];
                    float f5 = fArr2[i2 + 1];
                    int i3 = iG;
                    float f6 = fArr2[i2 + 2];
                    float f7 = fArr2[i2 + 3];
                    int i4 = iG4;
                    int i5 = (b1dVar3.a < f6 ? 1 : 0) & (f4 < b1dVar3.c ? 1 : 0) & (b1dVar3.b < f7 ? 1 : 0) & (f5 < b1dVar3.d ? 1 : 0);
                    if (!xg7.d0(b1dVar3, f4, f5) || !xg7.d0(b1dVar3, f6, f7)) {
                        i5 |= 2;
                    }
                    if (u4hVar.a(iG6) == xadVar) {
                        i5 |= 4;
                    }
                    builder.addCharacterBounds(i3, f4, f5, f6, f7, i5);
                    iG = i3 + 1;
                    iG4 = i4;
                }
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 && z3) {
            x4.j(builder, b1dVar4);
        }
        if (i6 >= 34 && z4) {
            o4.b(builder, u4hVar, b1dVar3);
        }
        j27Var.u().updateCursorAnchorInfo(view, builder.build());
        this.e = false;
    }
}
