package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class tal {
    public final rrf a;

    public tal(rrf rrfVar) {
        this.a = rrfVar;
    }

    public final String a(Uri uri, String str) {
        rrf rrfVar = uri != null ? (rrf) this.a.get(uri.toString()) : null;
        if (rrfVar == null) {
            return null;
        }
        return (String) rrfVar.get(str);
    }
}
