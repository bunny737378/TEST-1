package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.fsc;
import defpackage.tj9;
import defpackage.uj9;
import defpackage.vk9;
import defpackage.zj9;

/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedMenuView extends ListView implements tj9, vk9, AdapterView.OnItemClickListener {
    public static final int[] t = {R.attr.background, R.attr.divider};
    public uj9 q;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        fsc fscVarN = fsc.n(context, attributeSet, t, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(fscVarN.g(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(fscVarN.g(1));
        }
        fscVarN.p();
    }

    @Override // defpackage.tj9
    public final boolean a(zj9 zj9Var) {
        return this.q.r(zj9Var, null, 0);
    }

    @Override // defpackage.vk9
    public final void b(uj9 uj9Var) {
        this.q = uj9Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((zj9) getAdapter().getItem(i));
    }
}
