package defpackage;

import android.content.ClipData;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class ls implements fi2 {
    public final pe8 a;

    public ls(pe8 pe8Var) {
        this.a = pe8Var;
    }

    public final void a(di2 di2Var) {
        pe8 pe8Var = this.a;
        if (di2Var != null) {
            pe8Var.y().setPrimaryClip(di2Var.a());
        } else if (Build.VERSION.SDK_INT >= 28) {
            l50.c(pe8Var.y());
        } else {
            pe8Var.y().setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}
