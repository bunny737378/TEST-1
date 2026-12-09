package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.feature.widget.ToggleCalendarModeAction;

/* JADX INFO: loaded from: classes2.dex */
public final class loh extends la3 {
    public final /* synthetic */ ToggleCalendarModeAction A;
    public int B;
    public Context v;
    public u7k w;
    public ae0 x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public loh(ToggleCalendarModeAction toggleCalendarModeAction, la3 la3Var) {
        super(la3Var);
        this.A = toggleCalendarModeAction;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, null, null, this);
    }
}
