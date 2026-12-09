package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
public final class rie extends CharacterStyle implements UpdateAppearance {
    public final pie q;
    public final float t;
    public final f4b u = tl8.B(new ysf(9205357640488583168L));
    public final m14 v = gzf.a(new qie(this, (byte) 0));

    public rie(pie pieVar, float f) {
        this.q = pieVar;
        this.t = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        u6e.j0(textPaint, this.t);
        textPaint.setShader((Shader) this.v.getValue());
    }
}
