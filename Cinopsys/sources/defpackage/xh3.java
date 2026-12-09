package defpackage;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public final class xh3 {
    public final gt a;
    public final ai2 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public c4h j;
    public u4h k;
    public ana l;
    public b1d n;
    public b1d o;
    public final Object c = new Object();
    public gt5 m = ee2.N;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = vl8.a();
    public final Matrix r = new Matrix();

    public xh3(gt gtVar, ai2 ai2Var) {
        this.a = gtVar;
        this.b = ai2Var;
    }

    public final void a() {
        ai2 ai2Var = this.b;
        zj7 zj7Var = (zj7) ai2Var.u;
        InputMethodManager inputMethodManager = (InputMethodManager) zj7Var.getValue();
        gt gtVar = (gt) ai2Var.t;
        if (inputMethodManager.isActive(gtVar)) {
            gt5 gt5Var = this.m;
            float[] fArr = this.q;
            gt5Var.j(new vl8(fArr));
            this.a.s(fArr);
            Matrix matrix = this.r;
            jn4.d0(matrix, fArr);
            c4h c4hVar = this.j;
            c4hVar.getClass();
            ana anaVar = this.l;
            anaVar.getClass();
            u4h u4hVar = this.k;
            u4hVar.getClass();
            b1d b1dVar = this.n;
            b1dVar.getClass();
            b1d b1dVar2 = this.o;
            b1dVar2.getClass();
            ((InputMethodManager) zj7Var.getValue()).updateCursorAnchorInfo(gtVar, hz1.I(this.p, c4hVar, anaVar, u4hVar, matrix, b1dVar, b1dVar2, this.f, this.g, this.h, this.i));
            this.e = false;
        }
    }
}
