package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class jre {
    public final kre a;

    public jre(Context context, String str) {
        kre kreVar = new kre();
        this.a = kreVar;
        kreVar.a = context;
        kreVar.b = str;
    }

    public final kre a() {
        kre kreVar = this.a;
        if (TextUtils.isEmpty(kreVar.d)) {
            ds.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = kreVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return kreVar;
        }
        ds.i("Shortcut must have an intent");
        return null;
    }
}
