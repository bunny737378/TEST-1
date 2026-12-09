package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import defpackage.ppc;

/* JADX INFO: loaded from: classes2.dex */
public class AlertController$RecycleListView extends ListView {
    public final int q;
    public final int t;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ppc.t);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }
}
