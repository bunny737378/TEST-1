package defpackage;

import android.text.SegmentFinder;

/* JADX INFO: loaded from: classes2.dex */
public final class v50 extends SegmentFinder {
    public final /* synthetic */ oj8 a;

    public v50(oj8 oj8Var) {
        this.a = oj8Var;
    }

    public final int nextEndBoundary(int i) {
        return this.a.G(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.c(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.p(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.F(i);
    }
}
