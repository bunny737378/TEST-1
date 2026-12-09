package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class wdd extends h60 {
    /* JADX WARN: Illegal instructions before constructor call */
    public wdd() {
        String str;
        Locale locale = Locale.getDefault();
        HashMap map = ckk.a;
        if (map.containsKey(-1)) {
            str = ((String) map.get(-1)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) ckk.b.get(-1)) + ")";
        } else {
            str = "";
        }
        super(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, str), null, null));
    }

    public final int a() {
        return this.q.q;
    }
}
