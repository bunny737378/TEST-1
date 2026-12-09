package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class bk9 extends FrameLayout implements uj2 {
    public final CollapsibleActionView q;

    /* JADX WARN: Multi-variable type inference failed */
    public bk9(View view) {
        super(view.getContext());
        this.q = (CollapsibleActionView) view;
        addView(view);
    }
}
