package defpackage;

import android.graphics.RenderEffect;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class vv implements x3a {
    public final String[] a;
    public final w0d b;
    public RenderEffect[] c;
    public final spe d;

    public vv(sjb sjbVar, String[] strArr, RenderEffect[] renderEffectArr) {
        sjbVar.getClass();
        this.a = strArr;
        this.b = new w0d();
        this.c = (RenderEffect[]) Arrays.copyOf(renderEffectArr, renderEffectArr.length);
        this.d = sjbVar.a();
    }

    public final RenderEffect a(RenderEffect[] renderEffectArr, gt5 gt5Var) {
        this.c = (RenderEffect[]) Arrays.copyOf(renderEffectArr, renderEffectArr.length);
        return b(gt5Var);
    }

    public final RenderEffect b(gt5 gt5Var) {
        w0d w0dVar = this.b;
        gt5Var.j(w0dVar);
        return this.d.a(w0dVar, this.a, this.c);
    }
}
