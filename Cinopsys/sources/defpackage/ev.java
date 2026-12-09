package defpackage;

import android.content.Context;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final class ev implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ ev(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.q) {
            case 0:
                fv fvVar = (fv) this.t;
                Context context = view.getContext();
                if (!fvVar.d) {
                    context.getApplicationContext().registerComponentCallbacks(fvVar.e);
                    fvVar.d = true;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                fv fvVar = (fv) obj;
                Context context = view.getContext();
                if (fvVar.d) {
                    context.getApplicationContext().unregisterComponentCallbacks(fvVar.e);
                    fvVar.d = false;
                }
                break;
            case 1:
                o0 o0Var = (o0) obj;
                for (Object obj2 : sqh.o(o0Var)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                o0Var.e();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((p4g) obj).l(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
