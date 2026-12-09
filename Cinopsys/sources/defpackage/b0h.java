package defpackage;

import android.R;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public enum b0h {
    /* JADX INFO: Fake field, exist only in values array */
    Cut(o7g.b, R.string.cut, R.attr.actionModeCutDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Copy(o7g.c, R.string.copy, R.attr.actionModeCopyDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Paste(o7g.d, R.string.paste, R.attr.actionModePasteDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    SelectAll(o7g.e, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(o7g.f, Build.VERSION.SDK_INT <= 26 ? com.cinopsys.movieshows.R.string.androidx_compose_foundation_autofill : R.string.autofill, 0);

    public final Object q;
    public final int t;
    public final int u;

    b0h(Object obj, int i, int i2) {
        this.q = obj;
        this.t = i;
        this.u = i2;
    }
}
