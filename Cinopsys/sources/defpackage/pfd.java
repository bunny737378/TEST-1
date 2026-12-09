package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class pfd extends ViewGroup {
    public final byte q;
    public final ArrayList t;
    public final ArrayList u;
    public final oj8 v;
    public int w;

    public pfd(Context context) {
        super(context);
        this.q = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.t = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.u = arrayList2;
        this.v = new oj8((byte) 25);
        setClipChildren(false);
        qfd qfdVar = new qfd(context);
        addView(qfdVar);
        arrayList.add(qfdVar);
        arrayList2.add(qfdVar);
        this.w = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(ex exVar) {
        exVar.Q = null;
        leg.u0(exVar);
        oj8 oj8Var = this.v;
        qfd qfdVar = (qfd) ((LinkedHashMap) oj8Var.t).get(exVar);
        if (qfdVar != null) {
            qfdVar.c();
            LinkedHashMap linkedHashMap = (LinkedHashMap) oj8Var.t;
            qfd qfdVar2 = (qfd) linkedHashMap.get(exVar);
            if (qfdVar2 != null) {
            }
            linkedHashMap.remove(exVar);
            this.u.add(qfdVar);
        }
    }

    public final qfd b(ex exVar) {
        oj8 oj8Var = this.v;
        LinkedHashMap linkedHashMap = (LinkedHashMap) oj8Var.t;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) oj8Var.t;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) oj8Var.u;
        qfd qfdVar = (qfd) linkedHashMap.get(exVar);
        if (qfdVar != null) {
            return qfdVar;
        }
        ArrayList arrayList = this.u;
        arrayList.getClass();
        qfd qfdVar2 = (qfd) (arrayList.isEmpty() ? null : arrayList.remove(0));
        if (qfdVar2 == null) {
            int i = this.w;
            ArrayList arrayList2 = this.t;
            if (i > bn1.G(arrayList2)) {
                qfdVar2 = new qfd(getContext());
                addView(qfdVar2);
                arrayList2.add(qfdVar2);
            } else {
                qfdVar2 = (qfd) arrayList2.get(this.w);
                ex exVar2 = (ex) linkedHashMap3.get(qfdVar2);
                if (exVar2 != null) {
                    exVar2.Q = null;
                    leg.u0(exVar2);
                    qfd qfdVar3 = (qfd) linkedHashMap2.get(exVar2);
                    if (qfdVar3 != null) {
                    }
                    linkedHashMap2.remove(exVar2);
                    qfdVar2.c();
                }
            }
            int i2 = this.w;
            if (i2 < this.q - 1) {
                this.w = i2 + 1;
            } else {
                this.w = 0;
            }
        }
        linkedHashMap2.put(exVar, qfdVar2);
        linkedHashMap3.put(qfdVar2, exVar);
        return qfdVar2;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
