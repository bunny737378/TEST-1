package defpackage;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kzi extends fu5 implements gt5 {
    public static final kzi z = new kzi(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ViewParent viewParent = (ViewParent) obj;
        viewParent.getClass();
        return viewParent.getParent();
    }
}
