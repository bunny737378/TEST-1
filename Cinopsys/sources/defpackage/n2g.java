package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class n2g implements ViewGroup.OnHierarchyChangeListener {
    public final /* synthetic */ MainActivity q;

    public n2g(p2g p2gVar, MainActivity mainActivity) {
        this.q = mainActivity;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        if (vm4.o(view2)) {
            SplashScreenView splashScreenViewI = vm4.i(view2);
            WindowInsets windowInsetsBuild = zi1.d().build();
            windowInsetsBuild.getClass();
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            if (windowInsetsBuild == splashScreenViewI.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect)) {
                rect.isEmpty();
            }
            View decorView = this.q.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
