package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class wvi {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static wvi c;
    public final uug a;

    public wvi(uug uugVar) {
        this.a = uugVar;
    }

    public final boolean a(ar0 ar0Var) {
        if (TextUtils.isEmpty(ar0Var.c)) {
            return true;
        }
        long j = ar0Var.f + ar0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
