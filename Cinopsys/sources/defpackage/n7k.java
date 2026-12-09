package defpackage;

import com.cinopsys.movieshows.feature.widget.WidgetMarkWatchedWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class n7k extends la3 {
    public final /* synthetic */ WidgetMarkWatchedWorker A;
    public int B;
    public String v;
    public Object w;
    public k78 x;
    public k78 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7k(WidgetMarkWatchedWorker widgetMarkWatchedWorker, la3 la3Var) {
        super(la3Var);
        this.A = widgetMarkWatchedWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(this);
    }
}
