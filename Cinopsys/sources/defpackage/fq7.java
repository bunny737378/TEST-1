package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class fq7 implements ekb {
    public final View a;
    public final j27 b;
    public eq7 e;
    public z2h f;
    public fzi g;
    public Rect l;
    public final yp7 m;
    public gt5 c = new et6(23);
    public gt5 d = new et6(24);
    public c4h h = new c4h(4, h5h.b, "");
    public ww6 i = ww6.g;
    public final ArrayList j = new ArrayList();
    public final zj7 k = e77.H(ip7.u, new ok5((Object) this, (byte) 11));

    public fq7(View view, lv lvVar, j27 j27Var) {
        this.a = view;
        this.b = j27Var;
        this.m = new yp7(lvVar, j27Var);
    }

    @Override // defpackage.ekb
    public final InputConnection a(EditorInfo editorInfo) {
        c4h c4hVar = this.h;
        ry1.L(editorInfo, c4hVar.a.t, c4hVar.b, this.i);
        aq7 aq7Var = bq7.a;
        if (io4.d()) {
            io4.a().j(editorInfo);
        }
        y0d y0dVar = new y0d(this.h, new vjk(this), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(y0dVar));
        return y0dVar;
    }
}
