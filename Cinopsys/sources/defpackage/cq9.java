package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.cinopsys.movieshows.R;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class cq9 extends tw2 {
    public final bq9 A;
    public et5 w;
    public fq9 x;
    public long y;
    public final View z;

    public cq9(et5 et5Var, fq9 fq9Var, long j, View view, eh7 eh7Var, w04 w04Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.w = et5Var;
        this.x = fq9Var;
        this.y = j;
        this.z = view;
        Window window = getWindow();
        if (window == null) {
            ds.r("Dialog has no window");
            throw null;
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        v7h.p0(window, false);
        bq9 bq9Var = new bq9(getContext(), window);
        bq9Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        bq9Var.setClipChildren(false);
        bq9Var.setElevation(w04Var.y0(8.0f));
        bq9Var.setOutlineProvider(new x64((byte) 1));
        this.A = bq9Var;
        setContentView(bq9Var);
        bq9Var.setTag(R.id.view_tree_lifecycle_owner, tl8.n(view));
        bq9Var.setTag(R.id.view_tree_view_model_store_owner, ayc.B(view));
        bq9Var.setTag(R.id.view_tree_saved_state_registry_owner, ul8.z(view));
        e(this.w, this.x, this.y, eh7Var);
    }

    public final void e(et5 et5Var, fq9 fq9Var, long j, eh7 eh7Var) {
        int i;
        ick jakVar;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        this.w = et5Var;
        this.x = fq9Var;
        this.y = j;
        fq9Var.getClass();
        ViewGroup.LayoutParams layoutParams = this.z.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        boolean z = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        Window window = getWindow();
        window.getClass();
        window.setFlags(z ? 8192 : -8193, 8192);
        int iOrdinal = eh7Var.ordinal();
        if (iOrdinal == 0) {
            i = 0;
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return;
            }
            i = 1;
        }
        this.A.setLayoutDirection(i);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
        Window window4 = getWindow();
        window4.getClass();
        Window window5 = getWindow();
        window5.getClass();
        vgl vglVar = new vgl(window5.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            jakVar = new lak(window4, vglVar);
        } else if (i2 >= 30) {
            jakVar = new kak(window4, vglVar);
        } else {
            jakVar = i2 >= 26 ? new jak(window4, vglVar) : new iak(window4, vglVar);
        }
        Boolean bool = fq9Var.a;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = !ili.a(j, 0L) && ((double) rn3.I(j)) <= 0.5d;
        }
        jakVar.w0(zBooleanValue);
        Boolean bool2 = fq9Var.b;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = !ili.a(j, 0L) && ((double) rn3.I(j)) <= 0.5d;
        }
        jakVar.v0(zBooleanValue2);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.w.b();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
