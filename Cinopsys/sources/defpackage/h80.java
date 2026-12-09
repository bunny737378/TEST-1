package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class h80 extends SeekBar {
    public final i80 q;

    public h80(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        q7h.a(this, getContext());
        i80 i80Var = new i80(this);
        this.q = i80Var;
        i80Var.A(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i80 i80Var = this.q;
        h80 h80Var = i80Var.w;
        Drawable drawable = i80Var.x;
        if (drawable != null && drawable.isStateful() && drawable.setState(h80Var.getDrawableState())) {
            h80Var.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.q.x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.q.b0(canvas);
    }
}
