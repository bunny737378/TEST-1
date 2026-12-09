package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class a80 extends ImageButton {
    public final a70 q;
    public final iv t;
    public boolean u;

    public a80(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u = false;
        q7h.a(this, getContext());
        a70 a70Var = new a70(this);
        this.q = a70Var;
        a70Var.d(attributeSet, i);
        iv ivVar = new iv(this);
        this.t = ivVar;
        ivVar.k(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.a();
        }
        iv ivVar = this.t;
        if (ivVar != null) {
            ivVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        a70 a70Var = this.q;
        if (a70Var != null) {
            return a70Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a70 a70Var = this.q;
        if (a70Var != null) {
            return a70Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        xbh xbhVar;
        iv ivVar = this.t;
        if (ivVar == null || (xbhVar = (xbh) ivVar.c) == null) {
            return null;
        }
        return (ColorStateList) xbhVar.u;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        xbh xbhVar;
        iv ivVar = this.t;
        if (ivVar == null || (xbhVar = (xbh) ivVar.c) == null) {
            return null;
        }
        return (PorterDuff.Mode) xbhVar.v;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.t.b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        iv ivVar = this.t;
        if (ivVar != null) {
            ivVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        iv ivVar = this.t;
        if (ivVar != null && drawable != null && !this.u) {
            ivVar.a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (ivVar != null) {
            ivVar.a();
            if (this.u) {
                return;
            }
            ImageView imageView = (ImageView) ivVar.b;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(ivVar.a);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.u = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        iv ivVar = this.t;
        ImageView imageView = (ImageView) ivVar.b;
        if (i != 0) {
            Drawable drawableO = rpe.O(imageView.getContext(), i);
            if (drawableO != null) {
                zh4.a(drawableO);
            }
            imageView.setImageDrawable(drawableO);
        } else {
            imageView.setImageDrawable(null);
        }
        ivVar.a();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        iv ivVar = this.t;
        if (ivVar != null) {
            ivVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a70 a70Var = this.q;
        if (a70Var != null) {
            a70Var.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        iv ivVar = this.t;
        if (ivVar != null) {
            xbh xbhVar = (xbh) ivVar.c;
            if (xbhVar == null) {
                xbhVar = new xbh();
                ivVar.c = xbhVar;
            }
            xbhVar.u = colorStateList;
            xbhVar.t = true;
            ivVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        iv ivVar = this.t;
        if (ivVar != null) {
            xbh xbhVar = (xbh) ivVar.c;
            if (xbhVar == null) {
                xbhVar = new xbh();
                ivVar.c = xbhVar;
            }
            xbhVar.v = mode;
            xbhVar.q = true;
            ivVar.a();
        }
    }

    public a80(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }
}
