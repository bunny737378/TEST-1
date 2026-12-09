package coil3.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import defpackage.dw5;
import defpackage.e77;
import defpackage.ns7;

/* JADX INFO: loaded from: classes.dex */
public class ImageViewTarget extends dw5 {
    private final ImageView view;

    public ImageViewTarget(ImageView imageView) {
        this.view = imageView;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageViewTarget) && e77.i(this.view, ((ImageViewTarget) obj).view);
    }

    @Override // defpackage.dw5
    public Drawable getDrawable() {
        return getView().getDrawable();
    }

    public int hashCode() {
        return this.view.hashCode();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(ns7 ns7Var) {
        ns7Var.getClass();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(ns7 ns7Var) {
        ns7Var.getClass();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(ns7 ns7Var) {
        ns7Var.getClass();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(ns7 ns7Var) {
        ns7Var.getClass();
    }

    @Override // defpackage.dw5
    public void setDrawable(Drawable drawable) {
        getView().setImageDrawable(drawable);
    }

    public String toString() {
        return "ImageViewTarget(view=" + this.view + ")";
    }

    @Override // defpackage.l0j
    public ImageView getView() {
        return this.view;
    }
}
