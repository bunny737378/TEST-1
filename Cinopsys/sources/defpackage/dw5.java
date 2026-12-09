package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dw5 implements l0j, sgi, DefaultLifecycleObserver {
    private boolean isStarted;

    public abstract Drawable getDrawable();

    public void onError(qt6 qt6Var) {
        updateImage(qt6Var);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(ns7 ns7Var) {
        this.isStarted = true;
        updateAnimation();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(ns7 ns7Var) {
        this.isStarted = false;
        updateAnimation();
    }

    public void onSuccess(qt6 qt6Var) {
        updateImage(qt6Var);
    }

    public abstract void setDrawable(Drawable drawable);

    public final void updateAnimation() {
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void updateImage(qt6 qt6Var) {
        Drawable drawableI = qt6Var != null ? qgl.i(qt6Var, getView().getResources()) : null;
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable != null) {
            animatable.stop();
        }
        setDrawable(drawableI);
        updateAnimation();
    }

    public void onStart(qt6 qt6Var) {
        updateImage(qt6Var);
    }
}
