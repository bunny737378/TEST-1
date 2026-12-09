package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j6l {
    public final f4l a;

    public j6l(f4l f4lVar) {
        this.a = f4lVar;
    }

    public final boolean a() {
        k2l k2lVar = this.a.x;
        f4l.m(k2lVar);
        return Log.isLoggable(k2lVar.f0(), 3);
    }

    public final void b(String str, Bundle bundle) {
        String string;
        f4l f4lVar = this.a;
        n0l n0lVar = f4lVar.y;
        h3l h3lVar = f4lVar.w;
        f4l.m(n0lVar);
        n0lVar.P();
        if (f4lVar.b()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        f4l.k(h3lVar);
        h3lVar.M.i(string);
        e3l e3lVar = h3lVar.N;
        f4lVar.C.getClass();
        e3lVar.b(System.currentTimeMillis());
    }

    public final boolean c() {
        if (!d()) {
            return false;
        }
        f4l f4lVar = this.a;
        f4lVar.C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        h3l h3lVar = f4lVar.w;
        f4l.k(h3lVar);
        return jCurrentTimeMillis - h3lVar.N.a() > f4lVar.v.g0(null, z0l.s0);
    }

    public final boolean d() {
        h3l h3lVar = this.a.w;
        f4l.k(h3lVar);
        return h3lVar.N.a() > 0;
    }

    public j6l(m6l m6lVar, f4l f4lVar) {
        this.a = f4lVar;
    }
}
