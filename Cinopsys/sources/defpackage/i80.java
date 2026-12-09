package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class i80 extends j27 {
    public boolean A;
    public boolean B;
    public final h80 w;
    public Drawable x;
    public ColorStateList y;
    public PorterDuff.Mode z;

    public i80(h80 h80Var) {
        super((View) h80Var, (byte) 1);
        this.y = null;
        this.z = null;
        this.A = false;
        this.B = false;
        this.w = h80Var;
    }

    @Override // defpackage.j27
    public final void A(AttributeSet attributeSet, int i) {
        super.A(attributeSet, R.attr.seekBarStyle);
        h80 h80Var = this.w;
        Context context = h80Var.getContext();
        int[] iArr = ppc.g;
        fsc fscVarN = fsc.n(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        dzi.g(h80Var, h80Var.getContext(), iArr, attributeSet, (TypedArray) fscVarN.u, R.attr.seekBarStyle);
        Drawable drawableH = fscVarN.h(0);
        if (drawableH != null) {
            h80Var.setThumb(drawableH);
        }
        Drawable drawableG = fscVarN.g(1);
        Drawable drawable = this.x;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.x = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(h80Var);
            drawableG.setLayoutDirection(h80Var.getLayoutDirection());
            if (drawableG.isStateful()) {
                drawableG.setState(h80Var.getDrawableState());
            }
            Z();
        }
        h80Var.invalidate();
        if (typedArray.hasValue(3)) {
            this.z = zh4.b(typedArray.getInt(3, -1), this.z);
            this.B = true;
        }
        if (typedArray.hasValue(2)) {
            this.y = fscVarN.f(2);
            this.A = true;
        }
        fscVarN.p();
        Z();
    }

    public final void Z() {
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.A || this.B) {
                Drawable drawableMutate = drawable.mutate();
                this.x = drawableMutate;
                if (this.A) {
                    drawableMutate.setTintList(this.y);
                }
                if (this.B) {
                    this.x.setTintMode(this.z);
                }
                if (this.x.isStateful()) {
                    this.x.setState(this.w.getDrawableState());
                }
            }
        }
    }

    public final void b0(Canvas canvas) {
        if (this.x != null) {
            h80 h80Var = this.w;
            int max = h80Var.getMax();
            if (max > 1) {
                int intrinsicWidth = this.x.getIntrinsicWidth();
                int intrinsicHeight = this.x.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.x.setBounds(-i, -i2, i, i2);
                float width = ((h80Var.getWidth() - h80Var.getPaddingLeft()) - h80Var.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(h80Var.getPaddingLeft(), h80Var.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.x.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
