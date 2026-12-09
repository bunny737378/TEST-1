package defpackage;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xa1 implements sg5 {
    public final /* synthetic */ List q;

    public xa1(List list) {
        this.q = list;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        float fFloatValue = ((Number) obj).floatValue();
        RenderEffect renderEffectCreateBlurEffect = fFloatValue > 0.5f ? RenderEffect.createBlurEffect(fFloatValue, fFloatValue, Shader.TileMode.CLAMP) : null;
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setRenderEffect(renderEffectCreateBlurEffect);
        }
        return woi.a;
    }
}
