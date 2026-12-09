package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class s6l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ u8l t;

    public /* synthetic */ s6l(u8l u8lVar, byte b) {
        this.q = b;
        this.t = u8lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        u8l u8lVar = this.t;
        switch (b) {
            case 0:
                j6l j6lVar = u8lVar.E;
                f4l f4lVar = j6lVar.a;
                n0l n0lVar = f4lVar.y;
                u8l u8lVar2 = f4lVar.E;
                h3l h3lVar = f4lVar.w;
                f4l.m(n0lVar);
                n0lVar.P();
                if (j6lVar.d()) {
                    if (j6lVar.c()) {
                        f4l.k(h3lVar);
                        h3lVar.M.i(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        f4l.l(u8lVar2);
                        u8lVar2.k0("auto", "_cmpx", bundle);
                    } else {
                        f4l.k(h3lVar);
                        bc4 bc4Var = h3lVar.M;
                        String strH = bc4Var.h();
                        if (TextUtils.isEmpty(strH)) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.y.a("Cache still valid but referrer not found");
                        } else {
                            long j = 3600000;
                            long jA = h3lVar.N.a() / 3600000;
                            Uri uri = Uri.parse(strH);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                                j = j;
                            }
                            ((Bundle) pair.second).putLong("_cc", (jA - 1) * j);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            f4l.l(u8lVar2);
                            u8lVar2.k0(str2, "_cmp", (Bundle) pair.second);
                        }
                        bc4Var.i(null);
                    }
                    f4l.k(h3lVar);
                    h3lVar.N.b(0L);
                }
                break;
            case 1:
                u8lVar.z0("invalid_user_id");
                break;
            case 2:
                u8lVar.z0("invalid_user_id");
                break;
            case 3:
                u8lVar.P();
                f4l f4lVar2 = (f4l) u8lVar.q;
                h3l h3lVar2 = f4lVar2.w;
                k2l k2lVar2 = f4lVar2.x;
                f4l.k(h3lVar2);
                b3l b3lVar = h3lVar2.J;
                if (!b3lVar.c) {
                    b3lVar.c = true;
                    b3lVar.d = b3lVar.e.e0().getBoolean(b3lVar.a, b3lVar.b);
                }
                if (b3lVar.d) {
                    f4l.m(k2lVar2);
                    k2lVar2.E.a("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    e3l e3lVar = h3lVar2.K;
                    long jA2 = e3lVar.a();
                    e3lVar.b(1 + jA2);
                    if (jA2 >= 5) {
                        f4l.m(k2lVar2);
                        k2lVar2.A.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        b3lVar.a(true);
                    } else {
                        a0l a0lVar = u8lVar.G;
                        if (a0lVar == null) {
                            a0lVar = new a0l(u8lVar, f4lVar2, (byte) 3);
                            u8lVar.G = a0lVar;
                        }
                        a0lVar.b(0L);
                    }
                }
                break;
            default:
                u8lVar.z0("invalid_consent_type");
                break;
        }
    }
}
