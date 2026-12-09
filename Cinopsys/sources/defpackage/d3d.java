package defpackage;

import android.widget.RemoteViews;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class d3d {
    public static final d3d e = new d3d(new long[0], new RemoteViews[0], false, 1);
    public final long[] a;
    public final RemoteViews[] b;
    public final boolean c;
    public final int d;

    public d3d(long[] jArr, RemoteViews[] remoteViewsArr, boolean z, int i) {
        this.a = jArr;
        this.b = remoteViewsArr;
        this.c = z;
        this.d = i;
        if (jArr.length != remoteViewsArr.length) {
            ds.i("RemoteCollectionItems has different number of ids and views");
            throw null;
        }
        if (i < 1) {
            ds.i("View type count must be >= 1");
            throw null;
        }
        ArrayList arrayList = new ArrayList(remoteViewsArr.length);
        for (RemoteViews remoteViews : remoteViewsArr) {
            arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
        }
        int size = ql2.y1(ql2.C1(arrayList)).size();
        if (size <= this.d) {
            return;
        }
        ds.g(cg5.p(new StringBuilder("View type count is set to "), this.d, ", but the collection contains ", size, " different layout ids"));
        throw null;
    }
}
